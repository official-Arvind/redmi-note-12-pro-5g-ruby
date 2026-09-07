package de.greenrobot.dao.identityscope;

import de.greenrobot.dao.internal.LongHashMap;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class IdentityScopeLong<T> implements IdentityScope<Long, T> {
    private final LongHashMap<Reference<T>> map = new LongHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void clear() {
        this.lock.lock();
        try {
            this.map.clear();
        } finally {
            this.lock.unlock();
        }
    }

    public T get2(long j2) {
        this.lock.lock();
        try {
            Reference<T> reference = this.map.get(j2);
            this.lock.unlock();
            if (reference != null) {
                return reference.get();
            }
            return null;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public T get2NoLock(long j2) {
        Reference<T> reference = this.map.get(j2);
        if (reference != null) {
            return reference.get();
        }
        return null;
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void lock() {
        this.lock.lock();
    }

    public void put2(long j2, T t2) {
        this.lock.lock();
        try {
            this.map.put(j2, new WeakReference(t2));
        } finally {
            this.lock.unlock();
        }
    }

    public void put2NoLock(long j2, T t2) {
        this.map.put(j2, new WeakReference(t2));
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void reserveRoom(int i2) {
        this.map.reserveRoom(i2);
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void unlock() {
        this.lock.unlock();
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public boolean detach(Long l2, T t2) {
        boolean z2;
        this.lock.lock();
        try {
            if (get(l2) != t2 || t2 == null) {
                z2 = false;
            } else {
                remove(l2);
                z2 = true;
            }
            return z2;
        } finally {
            this.lock.unlock();
        }
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public T get(Long l2) {
        return get2(l2.longValue());
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public T getNoLock(Long l2) {
        return get2NoLock(l2.longValue());
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void put(Long l2, T t2) {
        put2(l2.longValue(), t2);
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void putNoLock(Long l2, T t2) {
        put2NoLock(l2.longValue(), t2);
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void remove(Long l2) {
        this.lock.lock();
        try {
            this.map.remove(l2.longValue());
        } finally {
            this.lock.unlock();
        }
    }

    @Override // de.greenrobot.dao.identityscope.IdentityScope
    public void remove(Iterable<Long> iterable) {
        this.lock.lock();
        try {
            Iterator<Long> it = iterable.iterator();
            while (it.hasNext()) {
                this.map.remove(it.next().longValue());
            }
            this.lock.unlock();
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }
}
