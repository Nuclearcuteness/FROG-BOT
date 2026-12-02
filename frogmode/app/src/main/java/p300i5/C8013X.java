package p300i5;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: i5.X */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8013X implements InterfaceC11625z {
    public static final int $stable;
    public static final C8013X INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C8013X c8013x = new C8013X();
        INSTANCE = c8013x;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.ui.watch.EmbedQualityLevelPayload", c8013x, 3);
        c11574s.m18855m("id", true);
        c11574s.m18855m("label", true);
        c11574s.m18855m("height", true);
        descriptor = c11574s;
    }

    private C8013X() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11561e, C11589d0.f49223a, c11561e};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C8031Z deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                i10 = mo15789a.mo16096w(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C8031Z(i8, i9, i10, str);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C8031Z c8031z) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c8031z, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c8031z.f33759a;
        if (mo16156n || i8 != -1) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str = c8031z.f33760b;
        if (mo16156n2 || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 1, str);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        int i9 = c8031z.f33761c;
        if (mo16156n3 || i9 != 0) {
            mo15800a.mo16158r(2, i9, serialDescriptor);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
