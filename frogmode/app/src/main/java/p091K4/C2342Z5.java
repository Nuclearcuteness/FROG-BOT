package p091K4;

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
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: K4.Z5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2342Z5 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2342Z5 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2342Z5 c2342z5 = new C2342Z5();
        INSTANCE = c2342z5;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.HanimeVideo", c2342z5, 9);
        c11574s.m18855m("id", false);
        c11574s.m18855m("name", true);
        c11574s.m18855m("slug", true);
        c11574s.m18855m("search_titles", true);
        c11574s.m18855m("brand", true);
        c11574s.m18855m("description", true);
        c11574s.m18855m("poster_url", true);
        c11574s.m18855m("released_at", true);
        c11574s.m18855m("tags", true);
        descriptor = c11574s;
    }

    private C2342Z5() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        InterfaceC0908g[] interfaceC0908gArr = C2370b6.f8540j;
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{C11561E.f49173a, c11589d0, c11589d0, c11589d0, c11589d0, c11589d0, c11589d0, c11589d0, interfaceC0908gArr[8].getValue()};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2370b6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        InterfaceC0908g[] interfaceC0908gArr = C2370b6.f8540j;
        List list = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    i9 = mo15789a.mo16096w(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str2 = mo15789a.mo16089i(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str3 = mo15789a.mo16089i(serialDescriptor, 3);
                    i8 |= 8;
                    break;
                case 4:
                    str4 = mo15789a.mo16089i(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    str5 = mo15789a.mo16089i(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                case 6:
                    str6 = mo15789a.mo16089i(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    str7 = mo15789a.mo16089i(serialDescriptor, 7);
                    i8 |= 128;
                    break;
                case 8:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 8, (KSerializer) interfaceC0908gArr[8].getValue(), list);
                    i8 |= 256;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2370b6(i8, i9, str, str2, str3, str4, str5, str6, str7, list);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2370b6 c2370b6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2370b6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c2370b6.f8541a, serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 1);
        String str = c2370b6.f8542b;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 1, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 2);
        String str2 = c2370b6.f8543c;
        if (mo16156n2 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 2, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 3);
        String str3 = c2370b6.f8544d;
        if (mo16156n3 || !AbstractC5444k.m9023c(str3, "")) {
            mo15800a.mo16149E(serialDescriptor, 3, str3);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 4);
        String str4 = c2370b6.f8545e;
        if (mo16156n4 || !AbstractC5444k.m9023c(str4, "")) {
            mo15800a.mo16149E(serialDescriptor, 4, str4);
        }
        boolean mo16156n5 = mo15800a.mo16156n(serialDescriptor, 5);
        String str5 = c2370b6.f8546f;
        if (mo16156n5 || !AbstractC5444k.m9023c(str5, "")) {
            mo15800a.mo16149E(serialDescriptor, 5, str5);
        }
        boolean mo16156n6 = mo15800a.mo16156n(serialDescriptor, 6);
        String str6 = c2370b6.f8547g;
        if (mo16156n6 || !AbstractC5444k.m9023c(str6, "")) {
            mo15800a.mo16149E(serialDescriptor, 6, str6);
        }
        boolean mo16156n7 = mo15800a.mo16156n(serialDescriptor, 7);
        String str7 = c2370b6.f8548h;
        if (mo16156n7 || !AbstractC5444k.m9023c(str7, "")) {
            mo15800a.mo16149E(serialDescriptor, 7, str7);
        }
        boolean mo16156n8 = mo15800a.mo16156n(serialDescriptor, 8);
        List list = c2370b6.f8549i;
        if (mo16156n8 || !AbstractC5444k.m9023c(list, C1157z.f3959m)) {
            mo15800a.mo16154i(serialDescriptor, 8, (KSerializer) C2370b6.f8540j[8].getValue(), list);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
