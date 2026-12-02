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

/* renamed from: K4.I6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2112I6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2112I6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2112I6 c2112i6 = new C2112I6();
        INSTANCE = c2112i6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KartoonsParser.SearchRow", c2112i6, 4);
        c11574s.m18855m("_id", true);
        c11574s.m18855m("title", true);
        c11574s.m18855m("releaseYear", true);
        c11574s.m18855m("category", true);
        descriptor = c11574s;
    }

    private C2112I6() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, AbstractC10108l.m16126e0(C11561E.f49173a), AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2140K6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Integer num = null;
        String str = null;
        String str2 = null;
        String str3 = null;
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
            } else if (mo18536n == 2) {
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 2, C11561E.f49173a, num);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2140K6(i8, num, str, str2, str3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2140K6 c2140k6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2140k6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2140k6.f7753a;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str2 = c2140k6.f7754b;
        if (mo16156n2 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 1, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        Integer num = c2140k6.f7755c;
        if (mo16156n3 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11561E.f49173a, num);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        String str3 = c2140k6.f7756d;
        if (mo16156n4 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str3);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
