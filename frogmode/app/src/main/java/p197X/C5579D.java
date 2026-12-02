package p197X;

import androidx.datastore.preferences.protobuf.AbstractC6103A;
import androidx.datastore.preferences.protobuf.AbstractC6130b;
import androidx.datastore.preferences.protobuf.AbstractC6148k;
import androidx.datastore.preferences.protobuf.AbstractC6174x;
import androidx.datastore.preferences.protobuf.C6105C;
import androidx.datastore.preferences.protobuf.C6125X;
import androidx.datastore.preferences.protobuf.C6126Y;
import androidx.datastore.preferences.protobuf.C6140g;
import androidx.datastore.preferences.protobuf.C6156o;
import androidx.datastore.preferences.protobuf.EnumC6173w0;
import androidx.datastore.preferences.protobuf.InterfaceC6129a0;
import java.nio.charset.Charset;
import org.chromium.net.UrlRequest;
import p442z0.AbstractC12295c;

/* renamed from: X.D */
/* loaded from: classes.dex */
public final class C5579D {

    /* renamed from: a */
    public int f22373a;

    /* renamed from: b */
    public int f22374b;

    /* renamed from: c */
    public int f22375c;

    /* renamed from: d */
    public final Object f22376d;

    public C5579D(AbstractC6148k abstractC6148k) {
        this.f22375c = 0;
        Charset charset = AbstractC6103A.f24613a;
        this.f22376d = abstractC6148k;
        abstractC6148k.f24717b = this;
    }

    /* renamed from: A */
    public static void m9195A(int i8) {
        if ((i8 & 3) != 0) {
            throw new C6105C("Failed to parse the message.");
        }
    }

    /* renamed from: B */
    public static void m9196B(int i8) {
        if ((i8 & 7) != 0) {
            throw new C6105C("Failed to parse the message.");
        }
    }

    /* renamed from: a */
    public int m9197a() {
        int i8 = this.f22375c;
        if (i8 != 0) {
            this.f22373a = i8;
            this.f22375c = 0;
        } else {
            this.f22373a = ((AbstractC6148k) this.f22376d).mo10455u();
        }
        int i9 = this.f22373a;
        if (i9 == 0 || i9 == this.f22374b) {
            return Integer.MAX_VALUE;
        }
        return i9 >>> 3;
    }

    /* renamed from: b */
    public int m9198b(int i8) {
        return ((C5580E) this.f22376d).f22379g[this.f22374b + i8];
    }

    /* renamed from: c */
    public Object m9199c(int i8) {
        return ((C5580E) this.f22376d).f22381i[this.f22375c + i8];
    }

    /* renamed from: d */
    public void m9200d(Object obj, InterfaceC6129a0 interfaceC6129a0, C6156o c6156o) {
        int i8 = this.f22374b;
        this.f22374b = ((this.f22373a >>> 3) << 3) | 4;
        try {
            interfaceC6129a0.mo10352d(obj, this, c6156o);
            if (this.f22373a == this.f22374b) {
            } else {
                throw new C6105C("Failed to parse the message.");
            }
        } finally {
            this.f22374b = i8;
        }
    }

    /* renamed from: e */
    public void m9201e(Object obj, InterfaceC6129a0 interfaceC6129a0, C6156o c6156o) {
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        int mo10456v = abstractC6148k.mo10456v();
        if (abstractC6148k.f24716a >= 100) {
            throw new C6105C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int mo10439e = abstractC6148k.mo10439e(mo10456v);
        abstractC6148k.f24716a++;
        interfaceC6129a0.mo10352d(obj, this, c6156o);
        abstractC6148k.mo10435a(0);
        abstractC6148k.f24716a--;
        abstractC6148k.mo10438d(mo10439e);
    }

    /* renamed from: f */
    public void m9202f(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Boolean.valueOf(abstractC6148k.mo10440f()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Boolean.valueOf(abstractC6148k.mo10440f()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: g */
    public C6140g m9203g() {
        m9221y(2);
        return ((AbstractC6148k) this.f22376d).mo10441g();
    }

    /* renamed from: h */
    public void m9204h(AbstractC6130b abstractC6130b) {
        int mo10455u;
        if ((this.f22373a & 7) != 2) {
            throw C6105C.m10314b();
        }
        do {
            ((C6126Y) abstractC6130b).add(m9203g());
            AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
            if (abstractC6148k.mo10437c()) {
                return;
            } else {
                mo10455u = abstractC6148k.mo10455u();
            }
        } while (mo10455u == this.f22373a);
        this.f22375c = mo10455u;
    }

    /* renamed from: i */
    public void m9205i(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 1) {
            do {
                ((C6126Y) abstractC6130b).add(Double.valueOf(abstractC6148k.mo10442h()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10456v = abstractC6148k.mo10456v();
        m9196B(mo10456v);
        int mo10436b = abstractC6148k.mo10436b() + mo10456v;
        do {
            ((C6126Y) abstractC6130b).add(Double.valueOf(abstractC6148k.mo10442h()));
        } while (abstractC6148k.mo10436b() < mo10436b);
    }

    /* renamed from: j */
    public void m9206j(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10443i()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10443i()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: k */
    public Object m9207k(EnumC6173w0 enumC6173w0, Class cls, C6156o c6156o) {
        int ordinal = enumC6173w0.ordinal();
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        switch (ordinal) {
            case 0:
                m9221y(1);
                return Double.valueOf(abstractC6148k.mo10442h());
            case 1:
                m9221y(5);
                return Float.valueOf(abstractC6148k.mo10446l());
            case 2:
                m9221y(0);
                return Long.valueOf(abstractC6148k.mo10448n());
            case 3:
                m9221y(0);
                return Long.valueOf(abstractC6148k.mo10457w());
            case 4:
                m9221y(0);
                return Integer.valueOf(abstractC6148k.mo10447m());
            case 5:
                m9221y(1);
                return Long.valueOf(abstractC6148k.mo10445k());
            case 6:
                m9221y(5);
                return Integer.valueOf(abstractC6148k.mo10444j());
            case 7:
                m9221y(0);
                return Boolean.valueOf(abstractC6148k.mo10440f());
            case 8:
                m9221y(2);
                return abstractC6148k.mo10454t();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                m9221y(2);
                InterfaceC6129a0 m10372a = C6125X.f24658c.m10372a(cls);
                AbstractC6174x mo10357i = m10372a.mo10357i();
                m9201e(mo10357i, m10372a, c6156o);
                m10372a.mo10353e(mo10357i);
                return mo10357i;
            case 11:
                return m9203g();
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                m9221y(0);
                return Integer.valueOf(abstractC6148k.mo10456v());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                m9221y(0);
                return Integer.valueOf(abstractC6148k.mo10443i());
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                m9221y(5);
                return Integer.valueOf(abstractC6148k.mo10449o());
            case AbstractC12295c.f51960e /* 15 */:
                m9221y(1);
                return Long.valueOf(abstractC6148k.mo10450p());
            case 16:
                m9221y(0);
                return Integer.valueOf(abstractC6148k.mo10451q());
            case 17:
                m9221y(0);
                return Long.valueOf(abstractC6148k.mo10452r());
        }
    }

    /* renamed from: l */
    public void m9208l(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 2) {
            int mo10456v = abstractC6148k.mo10456v();
            m9195A(mo10456v);
            int mo10436b = abstractC6148k.mo10436b() + mo10456v;
            do {
                ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10444j()));
            } while (abstractC6148k.mo10436b() < mo10436b);
            return;
        }
        if (i8 != 5) {
            throw C6105C.m10314b();
        }
        do {
            ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10444j()));
            if (abstractC6148k.mo10437c()) {
                return;
            } else {
                mo10455u = abstractC6148k.mo10455u();
            }
        } while (mo10455u == this.f22373a);
        this.f22375c = mo10455u;
    }

    /* renamed from: m */
    public void m9209m(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 1) {
            do {
                ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10445k()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10456v = abstractC6148k.mo10456v();
        m9196B(mo10456v);
        int mo10436b = abstractC6148k.mo10436b() + mo10456v;
        do {
            ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10445k()));
        } while (abstractC6148k.mo10436b() < mo10436b);
    }

    /* renamed from: n */
    public void m9210n(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 2) {
            int mo10456v = abstractC6148k.mo10456v();
            m9195A(mo10456v);
            int mo10436b = abstractC6148k.mo10436b() + mo10456v;
            do {
                ((C6126Y) abstractC6130b).add(Float.valueOf(abstractC6148k.mo10446l()));
            } while (abstractC6148k.mo10436b() < mo10436b);
            return;
        }
        if (i8 != 5) {
            throw C6105C.m10314b();
        }
        do {
            ((C6126Y) abstractC6130b).add(Float.valueOf(abstractC6148k.mo10446l()));
            if (abstractC6148k.mo10437c()) {
                return;
            } else {
                mo10455u = abstractC6148k.mo10455u();
            }
        } while (mo10455u == this.f22373a);
        this.f22375c = mo10455u;
    }

    /* renamed from: o */
    public void m9211o(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10447m()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10447m()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: p */
    public void m9212p(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10448n()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10448n()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: q */
    public void m9213q(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 2) {
            int mo10456v = abstractC6148k.mo10456v();
            m9195A(mo10456v);
            int mo10436b = abstractC6148k.mo10436b() + mo10456v;
            do {
                ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10449o()));
            } while (abstractC6148k.mo10436b() < mo10436b);
            return;
        }
        if (i8 != 5) {
            throw C6105C.m10314b();
        }
        do {
            ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10449o()));
            if (abstractC6148k.mo10437c()) {
                return;
            } else {
                mo10455u = abstractC6148k.mo10455u();
            }
        } while (mo10455u == this.f22373a);
        this.f22375c = mo10455u;
    }

    /* renamed from: r */
    public void m9214r(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 1) {
            do {
                ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10450p()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10456v = abstractC6148k.mo10456v();
        m9196B(mo10456v);
        int mo10436b = abstractC6148k.mo10436b() + mo10456v;
        do {
            ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10450p()));
        } while (abstractC6148k.mo10436b() < mo10436b);
    }

    /* renamed from: s */
    public void m9215s(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10451q()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10451q()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: t */
    public void m9216t(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10452r()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10452r()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: u */
    public void m9217u(AbstractC6130b abstractC6130b, boolean z8) {
        String mo10453s;
        int mo10455u;
        if ((this.f22373a & 7) != 2) {
            throw C6105C.m10314b();
        }
        do {
            AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
            if (z8) {
                m9221y(2);
                mo10453s = abstractC6148k.mo10454t();
            } else {
                m9221y(2);
                mo10453s = abstractC6148k.mo10453s();
            }
            ((C6126Y) abstractC6130b).add(mo10453s);
            if (abstractC6148k.mo10437c()) {
                return;
            } else {
                mo10455u = abstractC6148k.mo10455u();
            }
        } while (mo10455u == this.f22373a);
        this.f22375c = mo10455u;
    }

    /* renamed from: v */
    public void m9218v(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10456v()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Integer.valueOf(abstractC6148k.mo10456v()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: w */
    public void m9219w(AbstractC6130b abstractC6130b) {
        int mo10455u;
        int i8 = this.f22373a & 7;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (i8 == 0) {
            do {
                ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10457w()));
                if (abstractC6148k.mo10437c()) {
                    return;
                } else {
                    mo10455u = abstractC6148k.mo10455u();
                }
            } while (mo10455u == this.f22373a);
            this.f22375c = mo10455u;
            return;
        }
        if (i8 != 2) {
            throw C6105C.m10314b();
        }
        int mo10436b = abstractC6148k.mo10436b() + abstractC6148k.mo10456v();
        do {
            ((C6126Y) abstractC6130b).add(Long.valueOf(abstractC6148k.mo10457w()));
        } while (abstractC6148k.mo10436b() < mo10436b);
        m9220x(mo10436b);
    }

    /* renamed from: x */
    public void m9220x(int i8) {
        if (((AbstractC6148k) this.f22376d).mo10436b() != i8) {
            throw C6105C.m10317e();
        }
    }

    /* renamed from: y */
    public void m9221y(int i8) {
        if ((this.f22373a & 7) != i8) {
            throw C6105C.m10314b();
        }
    }

    /* renamed from: z */
    public boolean m9222z() {
        int i8;
        AbstractC6148k abstractC6148k = (AbstractC6148k) this.f22376d;
        if (abstractC6148k.mo10437c() || (i8 = this.f22373a) == this.f22374b) {
            return false;
        }
        return abstractC6148k.mo10458x(i8);
    }

    public C5579D(C5580E c5580e) {
        this.f22376d = c5580e;
    }
}
