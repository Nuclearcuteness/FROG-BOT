package p091K4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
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

/* renamed from: K4.sc */
/* loaded from: classes.dex */
public final /* synthetic */ class C2614sc implements InterfaceC11625z {
    public static final int $stable;
    public static final C2614sc INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2614sc c2614sc = new C2614sc();
        INSTANCE = c2614sc;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.TmdbSeasonSummary", c2614sc, 3);
        c11574s.m18855m("season_number", true);
        c11574s.m18855m("episode_count", true);
        c11574s.m18855m("air_date", true);
        descriptor = c11574s;
    }

    private C2614sc() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        KSerializer m16126e0 = AbstractC10108l.m16126e0(C11589d0.f49223a);
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11561e, c11561e, m16126e0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2642uc deserialize(Decoder decoder) {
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
                i10 = mo15789a.mo16096w(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                str = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2642uc(i8, i9, i10, str);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2642uc c2642uc) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2642uc, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c2642uc.f9476a;
        if (mo16156n || i8 != 0) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        int i9 = c2642uc.f9477b;
        if (mo16156n2 || i9 != 0) {
            mo15800a.mo16158r(1, i9, serialDescriptor);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        String str = c2642uc.f9478c;
        if (mo16156n3 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
