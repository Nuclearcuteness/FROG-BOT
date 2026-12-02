package p445z3;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;

/* renamed from: z3.K */
/* loaded from: classes3.dex */
public final class C12370K extends C12374O {

    /* renamed from: m */
    public final Class f52247m;

    public C12370K(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.f52247m = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    @Override // p445z3.C12374O, p445z3.AbstractC12375P
    /* renamed from: b */
    public final String mo19609b() {
        return this.f52247m.getName();
    }

    @Override // p445z3.C12374O
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final Enum mo19611d(String str) {
        Object obj;
        Class cls = this.f52247m;
        Object[] enumConstants = cls.getEnumConstants();
        AbstractC5444k.m9027g(enumConstants, "type.enumConstants");
        int length = enumConstants.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i8];
            if (AbstractC7056w.m12384B0(((Enum) obj).name(), str, true)) {
                break;
            }
            i8++;
        }
        Enum r42 = (Enum) obj;
        if (r42 != null) {
            return r42;
        }
        StringBuilder m8452w = AbstractC5147m.m8452w("Enum value ", str, " not found for type ");
        m8452w.append(cls.getName());
        m8452w.append('.');
        throw new IllegalArgumentException(m8452w.toString());
    }
}
