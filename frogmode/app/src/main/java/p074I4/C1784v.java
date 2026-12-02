package p074I4;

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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

/* renamed from: I4.v */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1784v implements InterfaceC11625z {
    public static final int $stable;
    public static final C1784v INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1784v c1784v = new C1784v();
        INSTANCE = c1784v;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.recs.TasteStore.StoredRating", c1784v, 4);
        c11574s.m18855m("id", false);
        c11574s.m18855m("status", false);
        c11574s.m18855m("score", true);
        c11574s.m18855m("updatedAtSec", true);
        descriptor = c11574s;
    }

    private C1784v() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11561E.f49173a, C11589d0.f49223a, C11616r.f49266a, C11567K.f49184a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1786x deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        double d8 = 0.0d;
        long j8 = 0;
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
                str = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                d8 = mo15789a.mo16094s(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                j8 = mo15789a.mo16091o(serialDescriptor, 3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1786x(i8, i9, str, d8, j8);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1786x c1786x) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1786x, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c1786x.f6355a, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 1, c1786x.f6356b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        double d8 = c1786x.f6357c;
        if (mo16156n || Double.compare(d8, 0.0d) != 0) {
            mo15800a.mo16160v(serialDescriptor, 2, d8);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        long j8 = c1786x.f6358d;
        if (mo16156n2 || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 3, j8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
