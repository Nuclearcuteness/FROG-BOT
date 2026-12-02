package p082J4;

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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: J4.t */
/* loaded from: classes.dex */
public final /* synthetic */ class C1926t implements InterfaceC11625z {
    public static final int $stable;
    public static final C1926t INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1926t c1926t = new C1926t();
        INSTANCE = c1926t;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.reminder.ScheduledReminder", c1926t, 6);
        c11574s.m18855m("id", false);
        c11574s.m18855m("mediaId", false);
        c11574s.m18855m("episode", false);
        c11574s.m18855m("title", false);
        c11574s.m18855m("airingAt", false);
        c11574s.m18855m("cover", true);
        descriptor = c11574s;
    }

    private C1926t() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        KSerializer m16126e0 = AbstractC10108l.m16126e0(c11589d0);
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11589d0, c11561e, c11561e, c11589d0, C11567K.f49184a, m16126e0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1928v deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    i9 = mo15789a.mo16096w(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    i10 = mo15789a.mo16096w(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str2 = mo15789a.mo16089i(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    j8 = mo15789a.mo16091o(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    str3 = (String) mo15789a.mo16093q(serialDescriptor, 5, C11589d0.f49223a, str3);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1928v(i8, str, i9, i10, str2, j8, str3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1928v c1928v) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1928v, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c1928v.f6959a);
        mo15800a.mo16158r(1, c1928v.f6960b, serialDescriptor);
        mo15800a.mo16158r(2, c1928v.f6961c, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 3, c1928v.f6962d);
        mo15800a.mo16147B(serialDescriptor, 4, c1928v.f6963e);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 5);
        String str = c1928v.f6964f;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 5, C11589d0.f49223a, str);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
