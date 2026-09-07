package com.xiaomi.onetrack;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ServiceQualityEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f1807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f1810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Integer f1811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f1814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Long f1815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Long f1816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Long f1817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Long f1818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Long f1819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Long f1820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Long f1821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Long f1822r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f1823s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f1824t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Map<String, Object> f1825u;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f1827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f1828c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f1829d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f1830e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f1831f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Integer f1832g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f1833h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private ResultType f1834i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Integer f1835j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Long f1836k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Long f1837l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private Long f1838m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private Long f1839n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private Long f1840o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Long f1841p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Long f1842q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Long f1843r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private OneTrack.NetType f1844s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private String f1845t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Map<String, Object> f1846u;

        public ServiceQualityEvent build() {
            return new ServiceQualityEvent(this);
        }

        public Builder setDnsLookupTime(Long l2) {
            this.f1836k = l2;
            return this;
        }

        public Builder setDuration(Long l2) {
            this.f1842q = l2;
            return this;
        }

        public Builder setExceptionTag(String str) {
            this.f1833h = str;
            return this;
        }

        public Builder setExtraParams(Map<String, Object> map) {
            this.f1846u = map;
            return this;
        }

        public Builder setHandshakeTime(Long l2) {
            this.f1838m = l2;
            return this;
        }

        public Builder setHost(String str) {
            this.f1827b = str;
            return this;
        }

        public Builder setIps(String... strArr) {
            if (strArr != null) {
                this.f1830e = TextUtils.join(",", strArr);
            }
            return this;
        }

        public Builder setNetSdkVersion(String str) {
            this.f1845t = str;
            return this;
        }

        public Builder setPath(String str) {
            this.f1829d = str;
            return this;
        }

        public Builder setPort(Integer num) {
            this.f1828c = num;
            return this;
        }

        public Builder setReceiveAllByteTime(Long l2) {
            this.f1841p = l2;
            return this;
        }

        public Builder setReceiveFirstByteTime(Long l2) {
            this.f1840o = l2;
            return this;
        }

        public Builder setRequestDataSendTime(Long l2) {
            this.f1839n = l2;
            return this;
        }

        public Builder setRequestNetType(OneTrack.NetType netType) {
            this.f1844s = netType;
            return this;
        }

        public Builder setRequestTimestamp(Long l2) {
            this.f1843r = l2;
            return this;
        }

        public Builder setResponseCode(Integer num) {
            this.f1831f = num;
            return this;
        }

        public Builder setResultType(ResultType resultType) {
            this.f1834i = resultType;
            return this;
        }

        public Builder setRetryCount(Integer num) {
            this.f1835j = num;
            return this;
        }

        public Builder setScheme(String str) {
            this.f1826a = str;
            return this;
        }

        public Builder setStatusCode(Integer num) {
            this.f1832g = num;
            return this;
        }

        public Builder setTcpConnectTime(Long l2) {
            this.f1837l = l2;
            return this;
        }
    }

    public enum ResultType {
        SUCCESS("ok"),
        FAILED("failed"),
        TIMEOUT("timeout");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f1848a;

        ResultType(String str) {
            this.f1848a = str;
        }

        public String getResultType() {
            return this.f1848a;
        }
    }

    public Long getDnsLookupTime() {
        return this.f1815k;
    }

    public Long getDuration() {
        return this.f1821q;
    }

    public String getExceptionTag() {
        return this.f1812h;
    }

    public Map<String, Object> getExtraParams() {
        return this.f1825u;
    }

    public Long getHandshakeTime() {
        return this.f1817m;
    }

    public String getHost() {
        return this.f1806b;
    }

    public String getIps() {
        return this.f1809e;
    }

    public String getNetSdkVersion() {
        return this.f1824t;
    }

    public String getPath() {
        return this.f1808d;
    }

    public Integer getPort() {
        return this.f1807c;
    }

    public Long getReceiveAllByteTime() {
        return this.f1820p;
    }

    public Long getReceiveFirstByteTime() {
        return this.f1819o;
    }

    public Long getRequestDataSendTime() {
        return this.f1818n;
    }

    public String getRequestNetType() {
        return this.f1823s;
    }

    public Long getRequestTimestamp() {
        return this.f1822r;
    }

    public Integer getResponseCode() {
        return this.f1810f;
    }

    public String getResultType() {
        return this.f1813i;
    }

    public Integer getRetryCount() {
        return this.f1814j;
    }

    public String getScheme() {
        return this.f1805a;
    }

    public Integer getStatusCode() {
        return this.f1811g;
    }

    public Long getTcpConnectTime() {
        return this.f1816l;
    }

    private ServiceQualityEvent(Builder builder) {
        this.f1805a = builder.f1826a;
        this.f1806b = builder.f1827b;
        this.f1807c = builder.f1828c;
        this.f1808d = builder.f1829d;
        this.f1809e = builder.f1830e;
        this.f1810f = builder.f1831f;
        this.f1811g = builder.f1832g;
        this.f1812h = builder.f1833h;
        this.f1813i = builder.f1834i != null ? builder.f1834i.getResultType() : null;
        this.f1814j = builder.f1835j;
        this.f1815k = builder.f1836k;
        this.f1816l = builder.f1837l;
        this.f1817m = builder.f1838m;
        this.f1819o = builder.f1840o;
        this.f1820p = builder.f1841p;
        this.f1822r = builder.f1843r;
        this.f1823s = builder.f1844s != null ? builder.f1844s.toString() : null;
        this.f1818n = builder.f1839n;
        this.f1821q = builder.f1842q;
        this.f1824t = builder.f1845t;
        this.f1825u = builder.f1846u;
    }
}
