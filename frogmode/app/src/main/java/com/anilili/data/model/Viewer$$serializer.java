package com.anilili.data.model;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p041E6.InterfaceC0904c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.AbstractC11581Z;
import p414v7.C11561E;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class Viewer$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final Viewer$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        Viewer$$serializer viewer$$serializer = new Viewer$$serializer();
        INSTANCE = viewer$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.Viewer", viewer$$serializer, 6);
        c11574s.m18855m("id", false);
        c11574s.m18855m("name", false);
        c11574s.m18855m("avatar", true);
        c11574s.m18855m("bannerImage", true);
        c11574s.m18855m("createdAt", true);
        c11574s.m18855m("statistics", true);
        descriptor = c11574s;
    }

    private Viewer$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{C11561E.f49173a, c11589d0, AbstractC10108l.m16126e0(UserAvatar$$serializer.INSTANCE), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(C11567K.f49184a), AbstractC10108l.m16126e0(ViewerStatistics$$serializer.INSTANCE)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Viewer deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        UserAvatar userAvatar = null;
        String str2 = null;
        Long l8 = null;
        ViewerStatistics viewerStatistics = null;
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
                    userAvatar = (UserAvatar) mo15789a.mo16093q(serialDescriptor, 2, UserAvatar$$serializer.INSTANCE, userAvatar);
                    i8 |= 4;
                    break;
                case 3:
                    str2 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str2);
                    i8 |= 8;
                    break;
                case 4:
                    l8 = (Long) mo15789a.mo16093q(serialDescriptor, 4, C11567K.f49184a, l8);
                    i8 |= 16;
                    break;
                case 5:
                    viewerStatistics = (ViewerStatistics) mo15789a.mo16093q(serialDescriptor, 5, ViewerStatistics$$serializer.INSTANCE, viewerStatistics);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new Viewer(i8, i9, str, userAvatar, str2, l8, viewerStatistics, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Viewer viewer) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(viewer, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        Viewer.write$Self$app_mobileRelease(viewer, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
