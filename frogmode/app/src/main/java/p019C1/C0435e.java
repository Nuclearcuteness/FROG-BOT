package p019C1;

import androidx.datastore.preferences.protobuf.AbstractC6103A;
import androidx.datastore.preferences.protobuf.AbstractC6174x;
import androidx.datastore.preferences.protobuf.C6105C;
import androidx.datastore.preferences.protobuf.C6140g;
import androidx.datastore.preferences.protobuf.C6150l;
import androidx.datastore.preferences.protobuf.InterfaceC6177z;
import java.io.FileInputStream;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import p001A0.C0020b;
import p002A1.C0027a;
import p009B0.C0307x;
import p010B1.C0310a;
import p010B1.C0312c;
import p010B1.C0313d;
import p010B1.C0314e;
import p010B1.C0315f;
import p010B1.C0316g;
import p041E6.C0907f;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p340m7.C10207e;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;
import p443z1.C12309L;
import p443z1.C12313P;
import p443z1.C12329d;
import p443z1.C12333f;
import p443z1.C12338h0;

/* renamed from: C1.e */
/* loaded from: classes.dex */
public final class C0435e {

    /* renamed from: a */
    public static final C0435e f1540a = new C0435e();

    /* renamed from: a */
    public static C0307x m1037a(C10207e c10207e, InterfaceC5040a interfaceC5040a) {
        C1157z c1157z = C1157z.f3959m;
        AbstractC5444k.m9028h(c10207e, "scope");
        C12309L c12309l = new C12309L(new C12313P(new C0020b(3, interfaceC5040a)), AbstractC4759u.m7871M(new C12333f(c1157z, null)), new C0027a(0), c10207e);
        return new C0307x(1, new C0307x(1, c12309l));
    }

    /* renamed from: b */
    public C0433c m1038b(FileInputStream fileInputStream) {
        byte[] bArr;
        try {
            C0312c m777o = C0312c.m777o(fileInputStream);
            C0433c m9595n = AbstractC5779a.m9595n(new AbstractC0437g[0]);
            Map m779m = m777o.m779m();
            AbstractC5444k.m9027g(m779m, "preferencesProto.preferencesMap");
            for (Map.Entry entry : m779m.entrySet()) {
                String str = (String) entry.getKey();
                C0316g c0316g = (C0316g) entry.getValue();
                AbstractC5444k.m9027g(str, "name");
                AbstractC5444k.m9027g(c0316g, "value");
                int m798C = c0316g.m798C();
                switch (m798C == 0 ? -1 : AbstractC0438h.f1542a[AbstractC11375i.m18602c(m798C)]) {
                    case -1:
                        throw new C12329d("Value case is null.", null);
                    case 0:
                    default:
                        throw new C0907f();
                    case 1:
                        m9595n.m1036f(AbstractC12295c.m19529f(str), Boolean.valueOf(c0316g.m799t()));
                        break;
                    case 2:
                        m9595n.m1036f(new C0436f(str), Float.valueOf(c0316g.m802x()));
                        break;
                    case 3:
                        m9595n.m1036f(new C0436f(str), Double.valueOf(c0316g.m801w()));
                        break;
                    case 4:
                        m9595n.m1036f(new C0436f(str), Integer.valueOf(c0316g.m803y()));
                        break;
                    case 5:
                        m9595n.m1036f(new C0436f(str), Long.valueOf(c0316g.m804z()));
                        break;
                    case 6:
                        C0436f c0436f = new C0436f(str);
                        String m796A = c0316g.m796A();
                        AbstractC5444k.m9027g(m796A, "value.string");
                        m9595n.m1036f(c0436f, m796A);
                        break;
                    case 7:
                        C0436f c0436f2 = new C0436f(str);
                        InterfaceC6177z m785o = c0316g.m797B().m785o();
                        AbstractC5444k.m9027g(m785o, "value.stringSet.stringsList");
                        m9595n.m1036f(c0436f2, AbstractC1147p.m2337w1(m785o));
                        break;
                    case 8:
                        C0436f c0436f3 = new C0436f(str);
                        C6140g m800u = c0316g.m800u();
                        int size = m800u.size();
                        if (size == 0) {
                            bArr = AbstractC6103A.f24614b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            m800u.mo10419j(size, bArr2);
                            bArr = bArr2;
                        }
                        AbstractC5444k.m9027g(bArr, "value.bytes.toByteArray()");
                        m9595n.m1036f(c0436f3, bArr);
                        break;
                    case 9:
                        throw new C12329d("Value not set.", null);
                }
            }
            return new C0433c(AbstractC1125G.m2235n0(m9595n.m1031a()), true);
        } catch (C6105C e3) {
            throw new C12329d("Unable to parse preferences proto.", e3);
        }
    }

    /* renamed from: c */
    public void m1039c(Object obj, C12338h0 c12338h0) {
        AbstractC6174x m10545a;
        Map m1031a = ((C0433c) obj).m1031a();
        C0310a m776n = C0312c.m776n();
        for (Map.Entry entry : m1031a.entrySet()) {
            C0436f c0436f = (C0436f) entry.getKey();
            Object value = entry.getValue();
            String str = c0436f.f1541a;
            if (value instanceof Boolean) {
                C0315f m786D = C0316g.m786D();
                boolean booleanValue = ((Boolean) value).booleanValue();
                m786D.m10547c();
                C0316g.m792q((C0316g) m786D.f24751n, booleanValue);
                m10545a = m786D.m10545a();
            } else if (value instanceof Float) {
                C0315f m786D2 = C0316g.m786D();
                float floatValue = ((Number) value).floatValue();
                m786D2.m10547c();
                C0316g.m793r((C0316g) m786D2.f24751n, floatValue);
                m10545a = m786D2.m10545a();
            } else if (value instanceof Double) {
                C0315f m786D3 = C0316g.m786D();
                double doubleValue = ((Number) value).doubleValue();
                m786D3.m10547c();
                C0316g.m790o((C0316g) m786D3.f24751n, doubleValue);
                m10545a = m786D3.m10545a();
            } else if (value instanceof Integer) {
                C0315f m786D4 = C0316g.m786D();
                int intValue = ((Number) value).intValue();
                m786D4.m10547c();
                C0316g.m794s((C0316g) m786D4.f24751n, intValue);
                m10545a = m786D4.m10545a();
            } else if (value instanceof Long) {
                C0315f m786D5 = C0316g.m786D();
                long longValue = ((Number) value).longValue();
                m786D5.m10547c();
                C0316g.m787l((C0316g) m786D5.f24751n, longValue);
                m10545a = m786D5.m10545a();
            } else if (value instanceof String) {
                C0315f m786D6 = C0316g.m786D();
                m786D6.m10547c();
                C0316g.m788m((C0316g) m786D6.f24751n, (String) value);
                m10545a = m786D6.m10545a();
            } else if (value instanceof Set) {
                C0315f m786D7 = C0316g.m786D();
                C0313d m784p = C0314e.m784p();
                AbstractC5444k.m9026f(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                m784p.m780d((Set) value);
                m786D7.m10547c();
                C0316g.m789n((C0316g) m786D7.f24751n, (C0314e) m784p.m10545a());
                m10545a = m786D7.m10545a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C0315f m786D8 = C0316g.m786D();
                byte[] bArr = (byte[]) value;
                C6140g c6140g = C6140g.f24691o;
                C6140g m10424h = C6140g.m10424h(bArr, 0, bArr.length);
                m786D8.m10547c();
                C0316g.m791p((C0316g) m786D8.f24751n, m10424h);
                m10545a = m786D8.m10545a();
            }
            m776n.getClass();
            str.getClass();
            m776n.m10547c();
            C0312c.m775l((C0312c) m776n.f24751n).put(str, (C0316g) m10545a);
        }
        C0312c c0312c = (C0312c) m776n.m10545a();
        int mo10377a = c0312c.mo10377a(null);
        Logger logger = C6150l.f24718q;
        if (mo10377a > 4096) {
            mo10377a = 4096;
        }
        C6150l c6150l = new C6150l(c12338h0, mo10377a);
        c0312c.mo10378b(c6150l);
        if (c6150l.f24723o > 0) {
            c6150l.m10495W();
        }
    }
}
