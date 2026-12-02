package p423w7;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;
import p009B0.C0307x;
import p041E6.C0907f;
import p042E7.C0943p;
import p050F6.C1144m;
import p100L4.C2792A;
import p195W6.AbstractC5444k;
import p431x7.AbstractC11931t;
import p431x7.C11906F;
import p431x7.C11909I;
import p431x7.C11919h;
import p431x7.C11933v;
import p431x7.C11935x;
import p431x7.C11936y;
import p431x7.EnumC11911K;
import p440y7.AbstractC12277a;

/* renamed from: w7.d */
/* loaded from: classes.dex */
public abstract class AbstractC11847d {

    /* renamed from: d */
    public static final C11846c f50142d = new C11846c(new C11854k(false, false, false, false, true, "    ", false, "type", true, EnumC11844a.f50139n), AbstractC12277a.f51872a);

    /* renamed from: a */
    public final C11854k f50143a;

    /* renamed from: b */
    public final C2792A f50144b;

    /* renamed from: c */
    public final C0307x f50145c = new C0307x(29);

    public AbstractC11847d(C11854k c11854k, C2792A c2792a) {
        this.f50143a = c11854k;
        this.f50144b = c2792a;
    }

    /* renamed from: a */
    public final Object m19037a(KSerializer kSerializer, AbstractC11857n abstractC11857n) {
        Decoder c11933v;
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        AbstractC5444k.m9028h(abstractC11857n, "element");
        if (abstractC11857n instanceof C11869z) {
            c11933v = new C11935x(this, (C11869z) abstractC11857n, (String) null, 12);
        } else if (abstractC11857n instanceof C11849f) {
            c11933v = new C11936y(this, (C11849f) abstractC11857n);
        } else {
            if (!(abstractC11857n instanceof C11863t) && !abstractC11857n.equals(C11866w.INSTANCE)) {
                throw new C0907f();
            }
            c11933v = new C11933v(this, (AbstractC11841E) abstractC11857n);
        }
        return c11933v.mo15791g(kSerializer);
    }

    /* renamed from: b */
    public final Object m19038b(String str, KSerializer kSerializer) {
        AbstractC5444k.m9028h(kSerializer, "deserializer");
        AbstractC5444k.m9028h(str, "string");
        C11909I c11909i = new C11909I(str);
        Object mo15791g = new C11906F(this, EnumC11911K.f50347o, c11909i, kSerializer.getDescriptor(), null).mo15791g(kSerializer);
        c11909i.m19108p();
        return mo15791g;
    }

    /* renamed from: c */
    public final String m19039c(KSerializer kSerializer, Object obj) {
        char[] cArr;
        AbstractC5444k.m9028h(kSerializer, "serializer");
        C0943p c0943p = new C0943p(5);
        C11919h c11919h = C11919h.f50374c;
        synchronized (c11919h) {
            C1144m c1144m = (C1144m) c11919h.f24717b;
            cArr = null;
            char[] cArr2 = (char[]) (c1144m.isEmpty() ? null : c1144m.removeLast());
            if (cArr2 != null) {
                c11919h.f24716a -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        c0943p.f3376o = cArr;
        try {
            AbstractC11931t.m19157j(this, c0943p, kSerializer, obj);
            return c0943p.toString();
        } finally {
            c0943p.m2038h();
        }
    }

    /* renamed from: d */
    public final AbstractC11857n m19040d(String str) {
        AbstractC5444k.m9028h(str, "string");
        return (AbstractC11857n) m19038b(str, C11859p.f50174a);
    }
}
