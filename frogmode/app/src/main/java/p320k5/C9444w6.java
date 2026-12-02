package p320k5;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

/* renamed from: k5.w6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9444w6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C9444w6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C9444w6 c9444w6 = new C9444w6();
        INSTANCE = c9444w6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.frogmode.skeleton.OfflineMedia", c9444w6, 10);
        c11574s.m18855m("mode", false);
        c11574s.m18855m("item", false);
        c11574s.m18855m("entry", false);
        c11574s.m18855m("label", false);
        c11574s.m18855m("parts", false);
        c11574s.m18855m("recordMs", true);
        c11574s.m18855m("created", true);
        c11574s.m18855m("unavailableCaptions", true);
        c11574s.m18855m("chapter", true);
        c11574s.m18855m("fullMusic", true);
        descriptor = c11574s;
    }

    private C9444w6() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C9462y6.f39946k;
        C11561E c11561e = C11561E.f49173a;
        C11567K c11567k = C11567K.f49184a;
        return new KSerializer[]{c11561e, C9114N2.INSTANCE, c11561e, C11589d0.f49223a, interfaceC0908gArr[4].getValue(), c11567k, c11567k, c11561e, AbstractC10108l.m16126e0(C9408s6.INSTANCE), C11594g.f49231a};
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
    public final C9462y6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C9462y6.f39946k;
        C9426u6 c9426u6 = null;
        C9132P2 c9132p2 = null;
        String str = null;
        List list = null;
        long j8 = 0;
        long j9 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    i9 = mo15789a.mo16096w(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    c9132p2 = (C9132P2) mo15789a.mo16095u(serialDescriptor, 1, C9114N2.INSTANCE, c9132p2);
                    i8 |= 2;
                    break;
                case 2:
                    i10 = mo15789a.mo16096w(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str = mo15789a.mo16089i(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 4, (KSerializer) interfaceC0908gArr[4].getValue(), list);
                    i8 |= 16;
                    break;
                case 5:
                    j8 = mo15789a.mo16091o(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    j9 = mo15789a.mo16091o(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    i11 = mo15789a.mo16096w(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                case 8:
                    c9426u6 = (C9426u6) mo15789a.mo16093q(serialDescriptor, 8, C9408s6.INSTANCE, c9426u6);
                    i8 |= 256;
                    break;
                case 9:
                    z9 = mo15789a.mo16088f(serialDescriptor, 9);
                    i8 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C9462y6(i8, i9, c9132p2, i10, str, list, j8, j9, i11, c9426u6, z9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C9462y6 c9462y6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c9462y6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c9462y6.f39947a, serialDescriptor);
        mo15800a.mo16154i(serialDescriptor, 1, C9114N2.INSTANCE, c9462y6.f39948b);
        mo15800a.mo16158r(2, c9462y6.f39949c, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 3, c9462y6.f39950d);
        mo15800a.mo16154i(serialDescriptor, 4, (KSerializer) C9462y6.f39946k[4].getValue(), c9462y6.f39951e);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 5);
        long j8 = c9462y6.f39952f;
        if (mo16156n || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 5, j8);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 6);
        long j9 = c9462y6.f39953g;
        if (mo16156n2 || j9 != 0) {
            mo15800a.mo16147B(serialDescriptor, 6, j9);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 7);
        int i8 = c9462y6.f39954h;
        if (mo16156n3 || i8 != 0) {
            mo15800a.mo16158r(7, i8, serialDescriptor);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 8);
        C9426u6 c9426u6 = c9462y6.f39955i;
        if (mo16156n4 || c9426u6 != null) {
            mo15800a.mo16150F(serialDescriptor, 8, C9408s6.INSTANCE, c9426u6);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 9);
        boolean z8 = c9462y6.f39956j;
        if (mo16156n5 || z8) {
            mo15800a.mo16148C(serialDescriptor, 9, z8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
