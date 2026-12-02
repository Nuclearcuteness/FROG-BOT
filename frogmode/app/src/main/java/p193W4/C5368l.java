package p193W4;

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
import p414v7.C11561E;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: W4.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5368l implements InterfaceC11625z {
    public static final int $stable;
    public static final C5368l INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C5368l c5368l = new C5368l();
        INSTANCE = c5368l;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.ui.manga.CommunityScheduleDay", c5368l, 4);
        c11574s.m18855m("date", false);
        c11574s.m18855m("fetchedAt", true);
        c11574s.m18855m("releases", true);
        c11574s.m18855m("failedSources", true);
        descriptor = c11574s;
    }

    private C5368l() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11589d0.f49223a, C11567K.f49184a, C5376n.f21820e[2].getValue(), C11561E.f49173a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C5376n deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C5376n.f21820e;
        String str = null;
        List list = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                j8 = mo15789a.mo16091o(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                list = (List) mo15789a.mo16095u(serialDescriptor, 2, (KSerializer) interfaceC0908gArr[2].getValue(), list);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                i9 = mo15789a.mo16096w(serialDescriptor, 3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C5376n(i8, str, j8, list, i9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C5376n c5376n) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c5376n, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c5376n.f21821a);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 1);
        long j8 = c5376n.f21822b;
        if (mo16156n || j8 != 0) {
            mo15800a.mo16147B(serialDescriptor, 1, j8);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 2);
        List list = c5376n.f21823c;
        if (mo16156n2 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 2, (KSerializer) C5376n.f21820e[2].getValue(), list);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 3);
        int i8 = c5376n.f21824d;
        if (mo16156n3 || i8 != 0) {
            mo15800a.mo16158r(3, i8, serialDescriptor);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
