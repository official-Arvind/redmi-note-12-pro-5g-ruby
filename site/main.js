// Cyberpunk Web Audio Synthesizer (Strict Browser Autoplay & Permission Compliant)
class CyberAudio {
  constructor() {
    this.ctx = null;
    this.muted = true; // MUST BE MUTED BY DEFAULT UNTIL EXPLICIT USER CONSENT
    this.ambientNodes = null;
  }

  init() {
    if (!this.ctx) {
      const AudioCtx = window.AudioContext || window.webkitAudioContext;
      if (AudioCtx) this.ctx = new AudioCtx();
    }
    if (this.ctx && this.ctx.state === 'suspended') {
      this.ctx.resume();
    }
  }

  startAmbient() {
    if (this.muted || this.ambientNodes || !this.ctx) return;
    try {
      // Gentle cybernetic background ambient drone (sub-bass detuned sine pad)
      const osc1 = this.ctx.createOscillator();
      const osc2 = this.ctx.createOscillator();
      const filter = this.ctx.createBiquadFilter();
      const gain = this.ctx.createGain();

      osc1.type = 'sine';
      osc1.frequency.setValueAtTime(55, this.ctx.currentTime); // A1 note
      osc2.type = 'triangle';
      osc2.frequency.setValueAtTime(55.4, this.ctx.currentTime); // Detuned beating

      filter.type = 'lowpass';
      filter.frequency.setValueAtTime(220, this.ctx.currentTime);

      gain.gain.setValueAtTime(0.0001, this.ctx.currentTime);
      gain.gain.exponentialRampToValueAtTime(0.012, this.ctx.currentTime + 3); // Soft ambient fade-in

      osc1.connect(filter);
      osc2.connect(filter);
      filter.connect(gain);
      gain.connect(this.ctx.destination);

      osc1.start();
      osc2.start();
      this.ambientNodes = { osc1, osc2, gain };
    } catch (e) {}
  }

  stopAmbient() {
    if (!this.ambientNodes || !this.ctx) return;
    try {
      const { osc1, osc2, gain } = this.ambientNodes;
      gain.gain.exponentialRampToValueAtTime(0.0001, this.ctx.currentTime + 0.8);
      setTimeout(() => {
        try {
          osc1.stop();
          osc2.stop();
        } catch(e) {}
        this.ambientNodes = null;
      }, 900);
    } catch(e) {
      this.ambientNodes = null;
    }
  }

  enable(userInitiated = true) {
    this.init();
    this.muted = false;
    this.startAmbient();
    if (userInitiated) this.success();
    localStorage.setItem('ruby_audio_consent', 'allowed');
    this.updateUI();
  }

  disable() {
    this.stopAmbient();
    this.muted = true;
    localStorage.setItem('ruby_audio_consent', 'denied');
    this.updateUI();
  }

  toggle() {
    if (this.muted) {
      this.enable(true);
    } else {
      this.disable();
    }
  }

  updateUI() {
    const soundToggle = document.getElementById('soundToggle');
    const soundIcon = document.getElementById('soundIcon');
    const soundText = document.getElementById('soundText');
    const banner = document.getElementById('audioConsentBanner');

    if (soundIcon) soundIcon.textContent = this.muted ? '🔇' : '🔊';
    if (soundText) soundText.textContent = this.muted ? 'SOUND: OFF' : 'SOUND: ON';
    if (soundToggle) {
      soundToggle.classList.toggle('active', !this.muted);
      soundToggle.title = this.muted ? 'Click to enable cyber audio & ambience' : 'Click to mute sound';
    }
    if (banner) {
      banner.classList.add('hidden');
    }
  }

  playTone(freq, type = 'sine', duration = 0.08, gainVal = 0.04) {
    if (this.muted) return;
    try {
      this.init();
      if (!this.ctx) return;
      const osc = this.ctx.createOscillator();
      const gain = this.ctx.createGain();
      osc.type = type;
      osc.frequency.setValueAtTime(freq, this.ctx.currentTime);
      gain.gain.setValueAtTime(gainVal, this.ctx.currentTime);
      gain.gain.exponentialRampToValueAtTime(0.0001, this.ctx.currentTime + duration);
      osc.connect(gain);
      gain.connect(this.ctx.destination);
      osc.start();
      osc.stop(this.ctx.currentTime + duration);
    } catch (e) {}
  }

  beep() { this.playTone(880, 'sine', 0.05, 0.03); }
  click() { this.playTone(440, 'triangle', 0.04, 0.02); }
  hover() { this.playTone(620, 'sine', 0.03, 0.015); }
  success() {
    this.playTone(587.33, 'sine', 0.08, 0.03);
    setTimeout(() => this.playTone(880, 'sine', 0.12, 0.03), 70);
  }
  error() {
    this.playTone(220, 'sawtooth', 0.15, 0.04);
  }
}

const audio = new CyberAudio();
window.soundFX = audio;

// Canvas Particle Engine
function initParticleCanvas(canvasId) {
  const canvas = document.getElementById(canvasId);
  if (!canvas) return;
  const ctx = canvas.getContext('2d');
  let width, height, particles = [];
  let mouse = { x: null, y: null };

  function resize() {
    width = canvas.width = canvas.parentElement.offsetWidth;
    height = canvas.height = canvas.parentElement.offsetHeight;
  }
  window.addEventListener('resize', resize);
  resize();

  window.addEventListener('mousemove', (e) => {
    const rect = canvas.getBoundingClientRect();
    mouse.x = e.clientX - rect.left;
    mouse.y = e.clientY - rect.top;
  });

  window.addEventListener('mouseleave', () => {
    mouse.x = null;
    mouse.y = null;
  });

  class Particle {
    constructor() {
      this.x = Math.random() * width;
      this.y = Math.random() * height;
      this.vx = (Math.random() - 0.5) * 0.7;
      this.vy = (Math.random() - 0.5) * 0.7;
      this.radius = Math.random() * 1.8 + 0.8;
      this.color = Math.random() > 0.4 ? 'rgba(0, 240, 255, ' : 'rgba(255, 51, 75, ';
    }
    update() {
      this.x += this.vx;
      this.y += this.vy;
      if (this.x < 0 || this.x > width) this.vx *= -1;
      if (this.y < 0 || this.y > height) this.vy *= -1;
    }
    draw() {
      ctx.beginPath();
      ctx.arc(this.x, this.y, this.radius, 0, Math.PI * 2);
      ctx.fillStyle = this.color + '0.7)';
      ctx.fill();
    }
  }

  const numParticles = Math.min(Math.floor(width / 18), 70);
  for (let i = 0; i < numParticles; i++) particles.push(new Particle());

  function animate() {
    ctx.clearRect(0, 0, width, height);
    for (let i = 0; i < particles.length; i++) {
      particles[i].update();
      particles[i].draw();

      for (let j = i + 1; j < particles.length; j++) {
        const dx = particles[i].x - particles[j].x;
        const dy = particles[i].y - particles[j].y;
        const dist = Math.sqrt(dx * dx + dy * dy);
        if (dist < 110) {
          ctx.beginPath();
          ctx.strokeStyle = `rgba(0, 240, 255, ${0.18 * (1 - dist / 110)})`;
          ctx.lineWidth = 0.6;
          ctx.moveTo(particles[i].x, particles[i].y);
          ctx.lineTo(particles[j].x, particles[j].y);
          ctx.stroke();
        }
      }

      if (mouse.x !== null && mouse.y !== null) {
        const dx = particles[i].x - mouse.x;
        const dy = particles[i].y - mouse.y;
        const dist = Math.sqrt(dx * dx + dy * dy);
        if (dist < 130) {
          ctx.beginPath();
          ctx.strokeStyle = `rgba(255, 51, 75, ${0.35 * (1 - dist / 130)})`;
          ctx.lineWidth = 1;
          ctx.moveTo(particles[i].x, particles[i].y);
          ctx.lineTo(mouse.x, mouse.y);
          ctx.stroke();
        }
      }
    }
    requestAnimationFrame(animate);
  }
  animate();
}

// Copy to Clipboard Utility with Visual Toast
function copyToClipboard(text, elem) {
  navigator.clipboard.writeText(text).then(() => {
    audio.success();
    const orig = elem.textContent;
    elem.textContent = 'COPIED!';
    elem.style.background = 'rgba(16, 185, 129, 0.3)';
    elem.style.color = '#10B981';
    setTimeout(() => {
      elem.textContent = orig;
      elem.style.background = '';
      elem.style.color = '';
    }, 1600);
  });
}

// Terminal Shell Emulator
function initTerminal(termId, inputId) {
  const terminal = document.getElementById(termId);
  const input = document.getElementById(inputId);
  if (!terminal || !input) return;

  const history = [];
  let histIdx = -1;

  function printLine(text, color = '#A5F3FC') {
    const line = document.createElement('div');
    line.style.color = color;
    line.innerHTML = text;
    terminal.appendChild(line);
    terminal.scrollTop = terminal.scrollHeight;
  }

  printLine('<span style="color:#00F0FF;font-weight:700;">REDMI NOTE 12 PRO 5G [RUBY] REVERSE-ENGINEERING CONSOLE v2.0</span>');
  printLine('Live Target Serial: <span style="color:#10B981;font-weight:700;">jv5ldujvww7tpfqo</span> (Dimensity 1080 / HyperOS 2.0)');
  printLine('Type <span style="color:#FFB800;font-weight:700;">help</span> to inspect available architectural diagnostics.\n');

  input.addEventListener('keydown', (e) => {
    if (e.key === 'Enter') {
      const rawCmd = input.value.trim();
      input.value = '';
      if (!rawCmd) return;

      audio.beep();
      printLine(`<span style="color:#FF334B;">arvind@ruby:~$</span> ${rawCmd}`, '#FFFFFF');
      history.push(rawCmd);
      histIdx = history.length;

      const args = rawCmd.split(' ');
      const cmd = args[0].toLowerCase();

      switch (cmd) {
        case 'help':
          printLine(`
Available commands:
  <span style="color:#00F0FF;">specs</span>          - Teardown SoC, GPU, ISP & hardware architecture
  <span style="color:#00F0FF;">packages [q]</span>   - Query 341 reverse engineered packages (e.g. 'packages joyose')
  <span style="color:#00F0FF;">partitions</span>     - Display dynamic super, mi_ext overlayfs and UFS map
  <span style="color:#00F0FF;">deadlock</span>       - Explain the F2FS kernel thread 9006 deadlock & permanent fix
  <span style="color:#00F0FF;">boot</span>           - Display 10-stage boot sequence from BootROM to Zygote
  <span style="color:#00F0FF;">hal</span>            - Display HAL summary (914 binderized interfaces)
  <span style="color:#00F0FF;">adb &lt;cmd&gt;</span>      - Show non-destructive adb snippet for active device
  <span style="color:#00F0FF;">matrix</span>         - Enable green matrix rain
  <span style="color:#00F0FF;">clear</span>          - Clear terminal output
          `);
          break;

        case 'specs':
          printLine(`
<span style="color:#FFB800;font-weight:700;">HARDWARE ARCHITECTURE:</span>
  SoC:       MediaTek Dimensity 1080 (MT6877V/TTZA), TSMC 6nm N6
  CPU:       2x Cortex-A78 @ 2.60 GHz + 6x Cortex-A55 @ 2.00 GHz
  GPU:       Mali-G68 MC4 @ 950 MHz (Vulkan 1.3, OpenGL ES 3.2)
  RAM:       6GB LPDDR4X (Dual-Channel 2133MHz, 17GB/s) + 4GB ZRAM
  Storage:   128GB UFS 2.2 Dual-LUN NAND (/data: F2FS encrypted)
  Camera:    Sony IMX766 50MP 1/1.56" OIS + MTK Imagiq 760 ISP
  Display:   6.67" 120Hz Flow AMOLED (10-bit, 1920Hz PWM)
          `);
          break;

        case 'packages':
          const q = args.slice(1).join(' ').toLowerCase();
          const pkgs = window.RUBY_PACKAGES || [];
          const matches = q ? pkgs.filter(p => p.pkg.toLowerCase().includes(q) || p.name.toLowerCase().includes(q)) : pkgs.slice(0, 10);
          printLine(`<span style="color:#10B981;">Found ${matches.length} matches${q ? ` for query '${q}'` : ' (showing first 10)'}:</span>`);
          matches.slice(0, 15).forEach(p => {
            printLine(`  [${p.category}] <span style="color:#00F0FF;">${p.pkg}</span> (v${p.versionName}, UID:${p.appId})`);
          });
          if (matches.length > 15) printLine(`  ... and ${matches.length - 15} more. View full database on Packages page.`);
          break;

        case 'partitions':
          printLine(`
<span style="color:#FFB800;font-weight:700;">STORAGE & PARTITION MAPPING:</span>
  /dev/block/sda      - UFS LUN 0 (boot0, preloader_a)
  /dev/block/sdb      - UFS LUN 1 (boot1, preloader_b)
  /dev/block/sdc      - UFS LUN 2 (User data & super container)
  /dev/block/dm-6     - system_a (AOSP core)
  /dev/block/dm-7     - vendor_a (MediaTek HALs)
  /dev/block/dm-8     - system_ext_a (Extended framework)
  /dev/block/dm-9     - product_a (HyperOS applications)
  /mnt/vendor/mi_ext  - dm-10 mounted via OVERLAYFS over /product/app & /system/framework
  /data               - F2FS with inline encryption, swappiness=60, min_free_kbytes=32MB
          `);
          break;

        case 'deadlock':
          printLine(`
<span style="color:#FF334B;font-weight:700;">FORENSIC AUTOPSY — F2FS DEADLOCK:</span>
  Victim:     system_server Thread 9006 holding WindowManagerGlobalLock
  State:      Kernel 'D' state (uninterruptible sleep) in walk_component / f2fs_fill_dentries
  Cause:      Concurrent installd.rmPackageDir unlinking staging directory during com.xiaomi.simactivate.service update
  Watchdog:   MediaTek hardware hang_detect fired, forcing reboot,hang_detect
  Permanent:  vm.swappiness=60, vm.min_free_kbytes=32768, vm.vfs_cache_pressure=70
              Applied persistently via /data/adb/service.d/99-hardware-finetune.sh
          `);
          break;

        case 'boot':
          printLine(`
<span style="color:#00F0FF;font-weight:700;">10-STAGE SECURE BOOT CHAIN:</span>
  1. BootROM (Silicon)       -> Validates Preloader via OEM eFuse
  2. Preloader (UFS LUN 0)   -> DRAM init, loads ATF BL31 & LK
  3. ATF BL31 (EL3)          -> PSCI & Trustonic TEE (Kinibi OS)
  4. Little Kernel (EL2)     -> Panel driver & AVB 2.0 validation
  5. VBMeta (SHA-256)        -> Authenticates boot, dtbo, super
  6. GKI Linux 5.10 (EL1)    -> Mounts ramdisk, starts PID 1 init
  7. dm-linear (liblp)       -> Assembles 9.12GB dynamic super
  8. OverlayFS (mi_ext)      -> Injects HyperOS into framework
  9. Zygisk Root (Magisk)    -> Applies finetune sysctl & zygote hook
  10. Zygote64 & Framework   -> miui-services.jar -> SystemUI
          `);
          break;

        case 'clear':
          terminal.innerHTML = '';
          break;

        case 'matrix':
          printLine('WAKE UP, NEO... THE MATRIX HAS YOU.', '#00FF66');
          break;

        default:
          audio.error();
          printLine(`command not found: ${cmd}. Type 'help' for commands.`, '#FF334B');
      }
    } else if (e.key === 'ArrowUp') {
      if (histIdx > 0) {
        histIdx--;
        input.value = history[histIdx] || '';
      }
    } else if (e.key === 'ArrowDown') {
      if (histIdx < history.length - 1) {
        histIdx++;
        input.value = history[histIdx] || '';
      } else {
        histIdx = history.length;
        input.value = '';
      }
    }
  });
}

// Global initialization
document.addEventListener('DOMContentLoaded', () => {
  initParticleCanvas('heroCanvas');
  initTerminal('terminalBody', 'terminalInput');

  // Audio Consent & Navigation Bar Toggle
  const soundBtn = document.getElementById('soundToggle');
  let banner = document.getElementById('audioConsentBanner');

  if (!banner) {
    banner = document.createElement('div');
    banner.id = 'audioConsentBanner';
    banner.className = 'audio-consent-hud hidden';
    banner.innerHTML = `
      <div class="audio-consent-info">
        <span class="audio-pulse-icon">🔊</span>
        <div>
          <div class="audio-hud-title">ENABLE CYBERNETIC SOUND ENGINE?</div>
          <div class="audio-hud-desc">Experience real-time Web Audio feedback, probe clicks & ambient synth. Browsers require explicit user consent.</div>
        </div>
      </div>
      <div class="audio-hud-buttons">
        <button id="btnGrantAudio" class="cyber-btn cyber-btn-sm cyber-btn-cyan">ACTIVATE SOUND</button>
        <button id="btnDismissAudio" class="cyber-btn cyber-btn-sm cyber-btn-secondary">KEEP MUTED</button>
      </div>
    `;
    document.body.appendChild(banner);
  }

  const grantAudioBtn = document.getElementById('btnGrantAudio');
  const dismissAudioBtn = document.getElementById('btnDismissAudio');

  const priorConsent = localStorage.getItem('ruby_audio_consent');
  if (priorConsent === 'allowed') {
    // If user previously permitted, initialize audio on first user touch/click anywhere
    const resumeOnInteraction = () => {
      audio.enable(false);
      document.removeEventListener('click', resumeOnInteraction);
      document.removeEventListener('keydown', resumeOnInteraction);
    };
    document.addEventListener('click', resumeOnInteraction, { once: true });
    document.addEventListener('keydown', resumeOnInteraction, { once: true });
  } else if (priorConsent === 'denied') {
    audio.disable();
  } else {
    // First time visitor: Ask permission via cyberpunk consent HUD banner
    if (banner) {
      setTimeout(() => {
        banner.classList.remove('hidden');
      }, 700);
    }
  }

  if (grantAudioBtn) {
    grantAudioBtn.addEventListener('click', () => {
      audio.enable(true);
    });
  }

  if (dismissAudioBtn) {
    dismissAudioBtn.addEventListener('click', () => {
      audio.disable();
    });
  }

  if (soundBtn) {
    soundBtn.addEventListener('click', () => {
      audio.toggle();
    });
  }

  // Enhanced 2D/3D Teardown View Switcher (X-Ray vs Studio Chassis)
  const btnViewXray = document.getElementById('btnViewXray');
  const btnViewStudio = document.getElementById('btnViewStudio');
  const phoneRenderImg = document.getElementById('phoneRenderImg');

  if (btnViewXray && btnViewStudio && phoneRenderImg) {
    btnViewXray.addEventListener('click', () => {
      audio.click();
      btnViewXray.classList.add('active');
      btnViewStudio.classList.remove('active');
      phoneRenderImg.style.opacity = '0.3';
      setTimeout(() => {
        phoneRenderImg.src = 'site/assets/ruby_clean_teardown.jpg';
        phoneRenderImg.style.opacity = '1';
      }, 150);
    });

    btnViewStudio.addEventListener('click', () => {
      audio.click();
      btnViewStudio.classList.add('active');
      btnViewXray.classList.remove('active');
      phoneRenderImg.style.opacity = '0.3';
      setTimeout(() => {
        phoneRenderImg.src = 'site/assets/ruby_studio_back.jpg';
        phoneRenderImg.style.opacity = '1';
      }, 150);
    });
  }

  // Hotspot interaction for teardown & 3D macro component card
  const hotspots = document.querySelectorAll('.hotspot');
  const chipTitle = document.getElementById('chipTitle');
  const chipSub = document.getElementById('chipSub');
  const chipDesc = document.getElementById('chipDesc');
  const partMacroImg = document.getElementById('partMacroImg');
  const partMacroTag = document.getElementById('partMacroTag');

  hotspots.forEach(spot => {
    spot.addEventListener('click', () => {
      audio.click();
      hotspots.forEach(s => s.classList.remove('active'));
      spot.classList.add('active');

      const chipId = spot.getAttribute('data-chip');
      const specs = window.RUBY_SPECS && window.RUBY_SPECS.hardwareTeardown;
      if (specs) {
        const item = specs.find(s => s.id === chipId);
        if (item) {
          if (chipTitle) chipTitle.textContent = item.name;
          if (chipSub) chipSub.textContent = item.chip;
          if (chipDesc) chipDesc.textContent = item.desc;
          if (partMacroImg && item.image) {
            partMacroImg.style.opacity = '0.2';
            setTimeout(() => {
              partMacroImg.src = item.image;
              partMacroImg.style.opacity = '1';
            }, 120);
          }
          if (partMacroTag && item.tag) {
            partMacroTag.textContent = item.tag;
          }
        }
      }
    });
  });
});
