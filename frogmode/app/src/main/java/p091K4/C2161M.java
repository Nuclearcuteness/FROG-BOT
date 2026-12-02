package p091K4;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

/* renamed from: K4.M */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2161M implements InterfaceC11625z {
    public static final int $stable;
    public static final C2161M INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2161M c2161m = new C2161M();
        INSTANCE = c2161m;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.AllAnimeMkissaCrypto.Scheme", c2161m, 8);
        c11574s.m18855m("saltMul", false);
        c11574s.m18855m("saltAdd", false);
        c11574s.m18855m("fragMul", false);
        c11574s.m18855m("fragAdd", false);
        c11574s.m18855m("bootPrefix", false);
        c11574s.m18855m("join", false);
        c11574s.m18855m("parts", false);
        c11574s.m18855m("omitEmptyLane", false);
        descriptor = c11574s;
    }

    private C2161M() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2189O.f7967i;
        C11561E c11561e = C11561E.f49173a;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11561e, c11561e, c11561e, c11561e, c11589d0, c11589d0, interfaceC0908gArr[6].getValue(), C11594g.f49231a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2189O deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2189O.f7967i;
        String str = null;
        String str2 = null;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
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
                    i10 = mo15789a.mo16096w(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    i11 = mo15789a.mo16096w(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    i12 = mo15789a.mo16096w(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    str = mo15789a.mo16089i(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    str2 = mo15789a.mo16089i(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 6, (KSerializer) interfaceC0908gArr[6].getValue(), list);
                    i8 |= 64;
                    break;
                case 7:
                    z9 = mo15789a.mo16088f(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2189O(i8, i9, i10, i11, i12, str, str2, list, z9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2189O c2189o) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2189o, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c2189o.f7970a, serialDescriptor);
        mo15800a.mo16158r(1, c2189o.f7971b, serialDescriptor);
        mo15800a.mo16158r(2, c2189o.f7972c, serialDescriptor);
        mo15800a.mo16158r(3, c2189o.f7973d, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 4, c2189o.f7974e);
        mo15800a.mo16149E(serialDescriptor, 5, c2189o.f7975f);
        mo15800a.mo16154i(serialDescriptor, 6, (KSerializer) C2189O.f7967i[6].getValue(), c2189o.f7976g);
        mo15800a.mo16148C(serialDescriptor, 7, c2189o.f7977h);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
