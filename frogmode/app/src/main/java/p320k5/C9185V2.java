package p320k5;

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
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: k5.V2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9185V2 implements InterfaceC11625z {
    public static final int $stable;
    public static final C9185V2 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C9185V2 c9185v2 = new C9185V2();
        INSTANCE = c9185v2;
        $stable = 8;
        C11574S c11574s = new C11574S("com.frogmode.skeleton.ListeningPlaylist", c9185v2, 3);
        c11574s.m18855m("id", false);
        c11574s.m18855m("name", false);
        c11574s.m18855m("songs", true);
        descriptor = c11574s;
    }

    private C9185V2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C9203X2.f38787d;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, interfaceC0908gArr[2].getValue()};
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
    public final C9203X2 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C9203X2.f38787d;
        String str = null;
        String str2 = null;
        List list = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str2 = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                list = (List) mo15789a.mo16095u(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), list);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C9203X2(i8, str, str2, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C9203X2 c9203x2) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c9203x2, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c9203x2.f38788a);
        mo15800a.mo16149E(serialDescriptor, 1, c9203x2.f38789b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        List list = c9203x2.f38790c;
        if (mo16156n || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 2, (KSerializer) C9203X2.f38787d[2].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
