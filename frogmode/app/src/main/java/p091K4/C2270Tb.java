package p091K4;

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

/* renamed from: K4.Tb */
/* loaded from: classes.dex */
public final /* synthetic */ class C2270Tb implements InterfaceC11625z {
    public static final int $stable;
    public static final C2270Tb INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2270Tb c2270Tb = new C2270Tb();
        INSTANCE = c2270Tb;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.TmdbEpisodeGroupSummary", c2270Tb, 4);
        c11574s.m18855m("id", true);
        c11574s.m18855m("type", true);
        c11574s.m18855m("group_count", true);
        c11574s.m18855m("episode_count", true);
        descriptor = c11574s;
    }

    private C2270Tb() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{C11589d0.f49223a, c11561e, c11561e, c11561e};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2296Vb deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                i9 = mo15789a.mo16096w(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                i10 = mo15789a.mo16096w(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                i11 = mo15789a.mo16096w(serialDescriptor, 3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2296Vb(i8, str, i9, i10, i11);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2296Vb c2296Vb) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2296Vb, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2296Vb.f8317a;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        int i8 = c2296Vb.f8318b;
        if (mo16156n2 || i8 != 0) {
            mo15800a.mo16158r(1, i8, serialDescriptor);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        int i9 = c2296Vb.f8319c;
        if (mo16156n3 || i9 != 0) {
            mo15800a.mo16158r(2, i9, serialDescriptor);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        int i10 = c2296Vb.f8320d;
        if (mo16156n4 || i10 != 0) {
            mo15800a.mo16158r(3, i10, serialDescriptor);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
