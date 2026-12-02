package p437y4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: y4.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12237r implements InterfaceC11625z {
    public static final int $stable;
    public static final C12237r INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C12237r c12237r = new C12237r();
        INSTANCE = c12237r;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.LocalCatalogEntry", c12237r, 11);
        c11574s.m18855m("id", false);
        c11574s.m18855m("title", false);
        c11574s.m18855m("poster", true);
        c11574s.m18855m("poster_color", true);
        c11574s.m18855m("year", true);
        c11574s.m18855m("status", true);
        c11574s.m18855m("format", true);
        c11574s.m18855m("episodes", true);
        c11574s.m18855m("score", true);
        c11574s.m18855m("popularity", true);
        c11574s.m18855m("genres", true);
        descriptor = c11574s;
    }

    private C12237r() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C12243t.f51728l;
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11561e, c11589d0, AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e), interfaceC0908gArr[10].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final C12243t deserialize(Decoder decoder) {
        InterfaceC0908g[] interfaceC0908gArr;
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr2 = C12243t.f51728l;
        Integer num = null;
        Integer num2 = null;
        List list = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        Integer num3 = null;
        String str4 = null;
        String str5 = null;
        Integer num4 = null;
        int i8 = 0;
        boolean z8 = true;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    continue;
                case 0:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    i9 = mo15789a.mo16096w(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    str = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str2);
                    i8 |= 4;
                    break;
                case 3:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                    i8 |= 8;
                    break;
                case 4:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    num3 = (Integer) mo15789a.mo16093q(serialDescriptor, 4, C11561E.f49173a, num3);
                    i8 |= 16;
                    break;
                case 5:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str4);
                    i8 |= 32;
                    break;
                case 6:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    str5 = (String) mo15789a.mo16093q(serialDescriptor, 6, C11589d0.f49223a, str5);
                    i8 |= 64;
                    break;
                case 7:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    num4 = (Integer) mo15789a.mo16093q(serialDescriptor, 7, C11561E.f49173a, num4);
                    i8 |= 128;
                    break;
                case 8:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    num = (Integer) mo15789a.mo16093q(serialDescriptor, 8, C11561E.f49173a, num);
                    i8 |= 256;
                    break;
                case 9:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    num2 = (Integer) mo15789a.mo16093q(serialDescriptor, 9, C11561E.f49173a, num2);
                    i8 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    break;
                case 10:
                    interfaceC0908gArr = interfaceC0908gArr2;
                    list = (List) mo15789a.mo16095u(serialDescriptor, 10, (KSerializer) interfaceC0908gArr2[10].getValue(), list);
                    i8 |= 1024;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
            interfaceC0908gArr2 = interfaceC0908gArr;
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C12243t(i8, i9, str, str2, str3, num3, str4, str5, num4, num, num2, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C12243t c12243t) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c12243t, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c12243t.f51729a, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 1, c12243t.f51730b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        String str = c12243t.f51731c;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        String str2 = c12243t.f51732d;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 4);
        Integer num = c12243t.f51733e;
        if (mo16156n3 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11561E.f49173a, num);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 5);
        String str3 = c12243t.f51734f;
        if (mo16156n4 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str3);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 6);
        String str4 = c12243t.f51735g;
        if (mo16156n5 || str4 != null) {
            mo15800a.mo16150F(serialDescriptor, 6, C11589d0.f49223a, str4);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 7);
        Integer num2 = c12243t.f51736h;
        if (mo16156n6 || num2 != null) {
            mo15800a.mo16150F(serialDescriptor, 7, C11561E.f49173a, num2);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 8);
        Integer num3 = c12243t.f51737i;
        if (mo16156n7 || num3 != null) {
            mo15800a.mo16150F(serialDescriptor, 8, C11561E.f49173a, num3);
        }
        boolean mo16156n8 = mo15800a.mo16156n(serialDescriptor, 9);
        Integer num4 = c12243t.f51738j;
        if (mo16156n8 || num4 != null) {
            mo15800a.mo16150F(serialDescriptor, 9, C11561E.f49173a, num4);
        }
        boolean mo16156n9 = mo15800a.mo16156n(serialDescriptor, 10);
        List list = c12243t.f51739k;
        if (mo16156n9 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 10, (KSerializer) C12243t.f51728l[10].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
