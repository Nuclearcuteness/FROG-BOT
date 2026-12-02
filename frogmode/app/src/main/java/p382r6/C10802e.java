package p382r6;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p356o6.C10353b;
import p356o6.C10354c;
import p356o6.InterfaceC10355d;
import p356o6.InterfaceC10356e;
import p356o6.InterfaceC10357f;
import p374q6.C10718a;
import p405u5.EnumC11316c;

/* renamed from: r6.e */
/* loaded from: classes3.dex */
public final class C10802e implements InterfaceC10356e {

    /* renamed from: f */
    public static final Charset f45978f = Charset.forName("UTF-8");

    /* renamed from: g */
    public static final C10354c f45979g;

    /* renamed from: h */
    public static final C10354c f45980h;

    /* renamed from: i */
    public static final C10718a f45981i;

    /* renamed from: a */
    public OutputStream f45982a;

    /* renamed from: b */
    public final HashMap f45983b;

    /* renamed from: c */
    public final HashMap f45984c;

    /* renamed from: d */
    public final C10718a f45985d;

    /* renamed from: e */
    public final C10804g f45986e = new C10804g(this);

    static {
        C10798a c10798a = new C10798a(1);
        HashMap hashMap = new HashMap();
        hashMap.put(InterfaceC10801d.class, c10798a);
        f45979g = new C10354c("key", Collections.unmodifiableMap(new HashMap(hashMap)));
        C10798a c10798a2 = new C10798a(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(InterfaceC10801d.class, c10798a2);
        f45980h = new C10354c("value", Collections.unmodifiableMap(new HashMap(hashMap2)));
        f45981i = new C10718a(1);
    }

    public C10802e(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2, C10718a c10718a) {
        this.f45982a = byteArrayOutputStream;
        this.f45983b = hashMap;
        this.f45984c = hashMap2;
        this.f45985d = c10718a;
    }

    /* renamed from: f */
    public static int m17342f(C10354c c10354c) {
        InterfaceC10801d interfaceC10801d = (InterfaceC10801d) ((Annotation) c10354c.f44212b.get(InterfaceC10801d.class));
        if (interfaceC10801d != null) {
            return ((C10798a) interfaceC10801d).f45974a;
        }
        throw new C10353b("Field has no @Protobuf config");
    }

    @Override // p356o6.InterfaceC10356e
    /* renamed from: a */
    public final InterfaceC10356e mo16582a(C10354c c10354c, long j8) {
        if (j8 == 0) {
            return this;
        }
        InterfaceC10801d interfaceC10801d = (InterfaceC10801d) ((Annotation) c10354c.f44212b.get(InterfaceC10801d.class));
        if (interfaceC10801d == null) {
            throw new C10353b("Field has no @Protobuf config");
        }
        m17346g(((C10798a) interfaceC10801d).f45974a << 3);
        m17347h(j8);
        return this;
    }

    /* renamed from: b */
    public final void m17343b(C10354c c10354c, int i8, boolean z8) {
        if (z8 && i8 == 0) {
            return;
        }
        InterfaceC10801d interfaceC10801d = (InterfaceC10801d) ((Annotation) c10354c.f44212b.get(InterfaceC10801d.class));
        if (interfaceC10801d == null) {
            throw new C10353b("Field has no @Protobuf config");
        }
        m17346g(((C10798a) interfaceC10801d).f45974a << 3);
        m17346g(i8);
    }

    /* renamed from: c */
    public final void m17344c(C10354c c10354c, Object obj, boolean z8) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z8 && charSequence.length() == 0) {
                return;
            }
            m17346g((m17342f(c10354c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f45978f);
            m17346g(bytes.length);
            this.f45982a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m17344c(c10354c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m17345e(f45981i, c10354c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (z8 && doubleValue == 0.0d) {
                return;
            }
            m17346g((m17342f(c10354c) << 3) | 1);
            this.f45982a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(doubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (z8 && floatValue == 0.0f) {
                return;
            }
            m17346g((m17342f(c10354c) << 3) | 5);
            this.f45982a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
            return;
        }
        if (obj instanceof Number) {
            long longValue = ((Number) obj).longValue();
            if (z8 && longValue == 0) {
                return;
            }
            InterfaceC10801d interfaceC10801d = (InterfaceC10801d) ((Annotation) c10354c.f44212b.get(InterfaceC10801d.class));
            if (interfaceC10801d == null) {
                throw new C10353b("Field has no @Protobuf config");
            }
            m17346g(((C10798a) interfaceC10801d).f45974a << 3);
            m17347h(longValue);
            return;
        }
        if (obj instanceof Boolean) {
            m17343b(c10354c, ((Boolean) obj).booleanValue() ? 1 : 0, z8);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z8 && bArr.length == 0) {
                return;
            }
            m17346g((m17342f(c10354c) << 3) | 2);
            m17346g(bArr.length);
            this.f45982a.write(bArr);
            return;
        }
        InterfaceC10355d interfaceC10355d = (InterfaceC10355d) this.f45983b.get(obj.getClass());
        if (interfaceC10355d != null) {
            m17345e(interfaceC10355d, c10354c, obj, z8);
            return;
        }
        InterfaceC10357f interfaceC10357f = (InterfaceC10357f) this.f45984c.get(obj.getClass());
        if (interfaceC10357f != null) {
            C10804g c10804g = this.f45986e;
            c10804g.f45988a = false;
            c10804g.f45990c = c10354c;
            c10804g.f45989b = z8;
            interfaceC10357f.mo16580a(obj, c10804g);
            return;
        }
        if (obj instanceof EnumC11316c) {
            m17343b(c10354c, ((EnumC11316c) obj).f48048m, true);
        } else if (obj instanceof Enum) {
            m17343b(c10354c, ((Enum) obj).ordinal(), true);
        } else {
            m17345e(this.f45985d, c10354c, obj, z8);
        }
    }

    @Override // p356o6.InterfaceC10356e
    /* renamed from: d */
    public final InterfaceC10356e mo16583d(C10354c c10354c, Object obj) {
        m17344c(c10354c, obj, true);
        return this;
    }

    /* renamed from: e */
    public final void m17345e(InterfaceC10355d interfaceC10355d, C10354c c10354c, Object obj, boolean z8) {
        C10799b c10799b = new C10799b();
        c10799b.f45975m = 0L;
        try {
            OutputStream outputStream = this.f45982a;
            this.f45982a = c10799b;
            try {
                interfaceC10355d.mo16580a(obj, this);
                this.f45982a = outputStream;
                long j8 = c10799b.f45975m;
                c10799b.close();
                if (z8 && j8 == 0) {
                    return;
                }
                m17346g((m17342f(c10354c) << 3) | 2);
                m17347h(j8);
                interfaceC10355d.mo16580a(obj, this);
            } catch (Throwable th) {
                this.f45982a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c10799b.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* renamed from: g */
    public final void m17346g(int i8) {
        while ((i8 & (-128)) != 0) {
            this.f45982a.write((i8 & 127) | 128);
            i8 >>>= 7;
        }
        this.f45982a.write(i8 & 127);
    }

    /* renamed from: h */
    public final void m17347h(long j8) {
        while (((-128) & j8) != 0) {
            this.f45982a.write((((int) j8) & 127) | 128);
            j8 >>>= 7;
        }
        this.f45982a.write(((int) j8) & 127);
    }
}
