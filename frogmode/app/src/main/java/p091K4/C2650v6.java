package p091K4;

import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0908g;
import p050F6.C1157z;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: K4.v6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2650v6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2650v6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2650v6 c2650v6 = new C2650v6();
        INSTANCE = c2650v6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KartoonsParser.Links", c2650v6, 1);
        c11574s.m18855m("links", true);
        descriptor = c11574s;
    }

    private C2650v6() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C2678x6.f9585b[0].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2678x6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2678x6.f9585b;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else {
                if (mo18536n != 0) {
                    throw new C10809e(mo18536n);
                }
                list = (List) mo15789a.mo16095u(serialDescriptor, 0, (KSerializer) interfaceC0908gArr[0].getValue(), list);
                i8 = 1;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2678x6(i8, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2678x6 c2678x6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2678x6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C2664w6 c2664w6 = C2678x6.Companion;
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        List list = c2678x6.f9586a;
        if (mo16156n || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 0, (KSerializer) C2678x6.f9585b[0].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
