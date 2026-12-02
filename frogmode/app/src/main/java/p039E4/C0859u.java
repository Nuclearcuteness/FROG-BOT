package p039E4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: E4.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0859u implements InterfaceC11625z {
    public static final int $stable;
    public static final C0859u INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C0859u c0859u = new C0859u();
        INSTANCE = c0859u;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.library.EpisodeResume", c0859u, 2);
        c11574s.m18855m("positionMs", true);
        c11574s.m18855m("durationMs", true);
        descriptor = c11574s;
    }

    private C0859u() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11567K c11567k = C11567K.f49184a;
        return new KSerializer[]{c11567k, c11567k};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C0861w deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        long j8 = 0;
        long j9 = 0;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                j8 = mo15789a.mo16091o(serialDescriptor, 0);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                j9 = mo15789a.mo16091o(serialDescriptor, 1);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C0861w(i8, j8, j9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C0861w c0861w) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c0861w, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        long j8 = c0861w.f3054a;
        if (mo16156n || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 0, j8);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        long j9 = c0861w.f3055b;
        if (mo16156n2 || j9 != 0) {
            mo15800a.mo16147B(serialDescriptor, 1, j9);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
