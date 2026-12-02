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
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

/* renamed from: K4.x8 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2680x8 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2680x8 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2680x8 c2680x8 = new C2680x8();
        INSTANCE = c2680x8;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.MalAnimeStatistics", c2680x8, 3);
        c11574s.m18855m("num_items", true);
        c11574s.m18855m("num_days_watched", true);
        c11574s.m18855m("mean_score", true);
        descriptor = c11574s;
    }

    private C2680x8() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11616r c11616r = C11616r.f49266a;
        return new KSerializer[]{C11561E.f49173a, c11616r, c11616r};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2708z8 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        double d8 = 0.0d;
        double d9 = 0.0d;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                d8 = mo15789a.mo16094s(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                d9 = mo15789a.mo16094s(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2708z8(d8, d9, i8, i9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2708z8 c2708z8) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2708z8, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c2708z8.f9676a;
        if (mo16156n || i8 != 0) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        double d8 = c2708z8.f9677b;
        if (mo16156n2 || Double.compare(d8, 0.0d) != 0) {
            mo15800a.mo16160v(serialDescriptor, 1, d8);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        double d9 = c2708z8.f9678c;
        if (mo16156n3 || Double.compare(d9, 0.0d) != 0) {
            mo15800a.mo16160v(serialDescriptor, 2, d9);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
