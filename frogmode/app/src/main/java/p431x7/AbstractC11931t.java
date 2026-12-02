package p431x7;

import com.google.android.gms.internal.cast.AbstractC6773z;
import java.lang.annotation.Annotation;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0203L;
import p009B0.C0307x;
import p042E7.C0943p;
import p100L4.C2792A;
import p141Q4.C3684h;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p244c1.AbstractC6456k;
import p304j$.util.concurrent.ConcurrentHashMap;
import p316k1.AbstractC8970b;
import p383r7.C10807c;
import p383r7.C10808d;
import p398t7.AbstractC11141e;
import p398t7.C11139c;
import p398t7.C11143g;
import p398t7.C11144h;
import p398t7.C11145i;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11857n;
import p423w7.C11869z;
import p423w7.InterfaceC11853j;
import p423w7.InterfaceC11861r;

/* renamed from: x7.t */
/* loaded from: classes.dex */
public abstract class AbstractC11931t {

    /* renamed from: a */
    public static final C11932u f50397a = new C11932u();

    /* renamed from: a */
    public static final C11929r m19148a(Number number, String str) {
        return new C11929r("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m19161n(str, -1)));
    }

    /* renamed from: b */
    public static final C11929r m19149b(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "keyDescriptor");
        return new C11929r("Value of type '" + serialDescriptor.mo15775b() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptor.mo15776c() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* renamed from: c */
    public static final C11927p m19150c(int i8, String str) {
        AbstractC5444k.m9028h(str, "message");
        if (i8 >= 0) {
            str = "Unexpected JSON token at offset " + i8 + ": " + str;
        }
        AbstractC5444k.m9028h(str, "message");
        return new C11927p(str);
    }

    /* renamed from: d */
    public static final C11927p m19151d(String str, CharSequence charSequence, int i8) {
        AbstractC5444k.m9028h(str, "message");
        AbstractC5444k.m9028h(charSequence, "input");
        return m19150c(i8, str + "\nJSON input: " + ((Object) m19161n(charSequence, i8)));
    }

    /* renamed from: e */
    public static final void m19152e(KSerializer kSerializer, KSerializer kSerializer2, String str) {
        if ((kSerializer instanceof C10807c) && AbstractC6773z.m12091q(kSerializer2.getDescriptor()).contains(str)) {
            StringBuilder m519t = AbstractC0203L.m519t("Sealed class '", kSerializer2.getDescriptor().mo15775b(), "' cannot be serialized as base class '", ((C10807c) kSerializer).getDescriptor().mo15775b(), "' because it has property name that conflicts with JSON class discriminator '");
            m519t.append(str);
            m519t.append("'. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            throw new IllegalStateException(m519t.toString().toString());
        }
    }

    /* renamed from: f */
    public static final SerialDescriptor m19153f(C2792A c2792a, SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        AbstractC5444k.m9028h(c2792a, "module");
        if (!AbstractC5444k.m9023c(serialDescriptor.mo15776c(), C11143g.f47443f)) {
            return serialDescriptor.mo15780g() ? m19153f(c2792a, serialDescriptor.mo15783k(0)) : serialDescriptor;
        }
        AbstractC6456k.m11129l(c2792a, serialDescriptor);
        return serialDescriptor;
    }

    /* renamed from: g */
    public static final byte m19154g(char c6) {
        if (c6 < '~') {
            return C11920i.f50376b[c6];
        }
        return (byte) 0;
    }

    /* renamed from: h */
    public static final void m19155h(AbstractC8970b abstractC8970b) {
        AbstractC5444k.m9028h(abstractC8970b, "kind");
        if (abstractC8970b instanceof C11144h) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (abstractC8970b instanceof AbstractC11141e) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (abstractC8970b instanceof C11139c) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    /* renamed from: i */
    public static final String m19156i(SerialDescriptor serialDescriptor, AbstractC11847d abstractC11847d) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        AbstractC5444k.m9028h(abstractC11847d, "json");
        for (Annotation annotation : serialDescriptor.mo15777d()) {
            if (annotation instanceof InterfaceC11853j) {
                return ((InterfaceC11853j) annotation).discriminator();
            }
        }
        return abstractC11847d.f50143a.f50170h;
    }

    /* renamed from: j */
    public static final void m19157j(AbstractC11847d abstractC11847d, C0943p c0943p, KSerializer kSerializer, Object obj) {
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(kSerializer, "serializer");
        new C11907G(abstractC11847d.f50143a.f50166d ? new C11925n(c0943p, abstractC11847d) : new C11922k(c0943p), abstractC11847d, EnumC11911K.f50347o, new InterfaceC11861r[EnumC11911K.f50352t.mo2237a()]).mo15811s(kSerializer, obj);
    }

    /* renamed from: k */
    public static final int m19158k(SerialDescriptor serialDescriptor, AbstractC11847d abstractC11847d, String str) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(str, "name");
        m19162o(serialDescriptor, abstractC11847d);
        int mo15774a = serialDescriptor.mo15774a(str);
        if (mo15774a != -3 || !abstractC11847d.f50143a.f50171i) {
            return mo15774a;
        }
        C11932u c11932u = f50397a;
        C3684h c3684h = new C3684h(serialDescriptor, 3, abstractC11847d);
        C0307x c0307x = abstractC11847d.f50145c;
        c0307x.getClass();
        Object m744w = c0307x.m744w(serialDescriptor, c11932u);
        if (m744w == null) {
            m744w = c3684h.mo15a();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c0307x.f990n;
            Object obj = concurrentHashMap.get(serialDescriptor);
            if (obj == null) {
                obj = new ConcurrentHashMap(2);
                concurrentHashMap.put(serialDescriptor, obj);
            }
            ((Map) obj).put(c11932u, m744w);
        }
        Integer num = (Integer) ((Map) m744w).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* renamed from: l */
    public static final int m19159l(SerialDescriptor serialDescriptor, AbstractC11847d abstractC11847d, String str, String str2) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "suffix");
        int m19158k = m19158k(serialDescriptor, abstractC11847d, str);
        if (m19158k != -3) {
            return m19158k;
        }
        throw new C10808d(serialDescriptor.mo15775b() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* renamed from: m */
    public static final void m19160m(AbstractC11912a abstractC11912a, String str) {
        abstractC11912a.m19109q("Trailing comma before the end of JSON ".concat(str), abstractC11912a.f50355a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    /* renamed from: n */
    public static final CharSequence m19161n(CharSequence charSequence, int i8) {
        AbstractC5444k.m9028h(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i8 != -1) {
                int i9 = i8 - 30;
                int i10 = i8 + 30;
                String str = i9 <= 0 ? "" : ".....";
                String str2 = i10 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (i9 < 0) {
                    i9 = 0;
                }
                int length = charSequence.length();
                if (i10 > length) {
                    i10 = length;
                }
                sb.append(charSequence.subSequence(i9, i10).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* renamed from: o */
    public static final void m19162o(SerialDescriptor serialDescriptor, AbstractC11847d abstractC11847d) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        AbstractC5444k.m9028h(abstractC11847d, "json");
        AbstractC5444k.m9023c(serialDescriptor.mo15776c(), C11145i.f47445f);
    }

    /* renamed from: p */
    public static final Object m19163p(AbstractC11847d abstractC11847d, String str, C11869z c11869z, KSerializer kSerializer) {
        AbstractC5444k.m9028h(abstractC11847d, "<this>");
        AbstractC5444k.m9028h(str, "discriminator");
        return new C11935x(abstractC11847d, c11869z, str, kSerializer.getDescriptor()).mo15791g(kSerializer);
    }

    /* renamed from: q */
    public static final EnumC11911K m19164q(SerialDescriptor serialDescriptor, AbstractC11847d abstractC11847d) {
        AbstractC5444k.m9028h(abstractC11847d, "<this>");
        AbstractC5444k.m9028h(serialDescriptor, "desc");
        AbstractC8970b mo15776c = serialDescriptor.mo15776c();
        if (mo15776c instanceof C11139c) {
            return EnumC11911K.f50350r;
        }
        if (AbstractC5444k.m9023c(mo15776c, C11145i.f47446g)) {
            return EnumC11911K.f50348p;
        }
        if (!AbstractC5444k.m9023c(mo15776c, C11145i.f47447h)) {
            return EnumC11911K.f50347o;
        }
        SerialDescriptor m19153f = m19153f(abstractC11847d.f50144b, serialDescriptor.mo15783k(0));
        AbstractC8970b mo15776c2 = m19153f.mo15776c();
        if ((mo15776c2 instanceof AbstractC11141e) || AbstractC5444k.m9023c(mo15776c2, C11144h.f47444f)) {
            return EnumC11911K.f50349q;
        }
        throw m19149b(m19153f);
    }

    /* renamed from: r */
    public static final void m19165r(AbstractC11912a abstractC11912a, Number number) {
        AbstractC11912a.m19094r(abstractC11912a, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    /* renamed from: s */
    public static final void m19166s(String str, AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "element");
        StringBuilder m8452w = AbstractC5147m.m8452w("Class with serial name ", str, " cannot be serialized polymorphically because it is represented as ");
        m8452w.append(AbstractC5458y.m9035a(abstractC11857n.getClass()).m9017c());
        m8452w.append(". Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
        throw new C11929r(m8452w.toString());
    }

    /* renamed from: t */
    public static final String m19167t(byte b8) {
        return b8 == 1 ? "quotation mark '\"'" : b8 == 2 ? "string escape sequence '\\'" : b8 == 4 ? "comma ','" : b8 == 5 ? "colon ':'" : b8 == 6 ? "start of the object '{'" : b8 == 7 ? "end of the object '}'" : b8 == 8 ? "start of the array '['" : b8 == 9 ? "end of the array ']'" : b8 == 10 ? "end of the input" : b8 == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }

    /* renamed from: u */
    public static final String m19168u(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m19161n(str2, -1));
    }
}
