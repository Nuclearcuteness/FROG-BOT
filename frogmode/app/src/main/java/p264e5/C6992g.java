package p264e5;

import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.DiscoverFilters$$serializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: e5.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6992g implements InterfaceC11625z {
    public static final int $stable;
    public static final C6992g INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C6992g c6992g = new C6992g();
        INSTANCE = c6992g;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.ui.search.DiscoveryCartridge", c6992g, 3);
        c11574s.m18855m("id", false);
        c11574s.m18855m("name", false);
        c11574s.m18855m("filters", false);
        descriptor = c11574s;
    }

    private C6992g() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, DiscoverFilters$$serializer.INSTANCE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C6996i deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        DiscoverFilters discoverFilters = null;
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
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                discoverFilters = (DiscoverFilters) mo15789a.mo16095u(serialDescriptor, 2, DiscoverFilters$$serializer.INSTANCE, discoverFilters);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C6996i(i8, str, str2, discoverFilters);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C6996i c6996i) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c6996i, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c6996i.f28178a);
        mo15800a.mo16149E(serialDescriptor, 1, c6996i.f28179b);
        mo15800a.mo16154i(serialDescriptor, 2, DiscoverFilters$$serializer.INSTANCE, c6996i.f28180c);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
