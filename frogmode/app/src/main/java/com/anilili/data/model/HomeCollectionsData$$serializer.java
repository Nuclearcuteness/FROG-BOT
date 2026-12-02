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
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes.dex */
public /* synthetic */ class HomeCollectionsData$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final HomeCollectionsData$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        HomeCollectionsData$$serializer homeCollectionsData$$serializer = new HomeCollectionsData$$serializer();
        INSTANCE = homeCollectionsData$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.HomeCollectionsData", homeCollectionsData$$serializer, 6);
        c11574s.m18855m("spotlight", true);
        c11574s.m18855m("newest", true);
        c11574s.m18855m("popular", true);
        c11574s.m18855m("movies", true);
        c11574s.m18855m("topRated", true);
        c11574s.m18855m("upcoming", true);
        descriptor = c11574s;
    }

    private HomeCollectionsData$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        Page$$serializer page$$serializer = Page$$serializer.INSTANCE;
        return new KSerializer[]{AbstractC10108l.m16126e0(page$$serializer), AbstractC10108l.m16126e0(SchedulePage$$serializer.INSTANCE), AbstractC10108l.m16126e0(page$$serializer), AbstractC10108l.m16126e0(page$$serializer), AbstractC10108l.m16126e0(page$$serializer), AbstractC10108l.m16126e0(page$$serializer)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final HomeCollectionsData deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Page page = null;
        SchedulePage schedulePage = null;
        Page page2 = null;
        Page page3 = null;
        Page page4 = null;
        Page page5 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    page = (Page) mo15789a.mo16093q(serialDescriptor, 0, Page$$serializer.INSTANCE, page);
                    i8 |= 1;
                    break;
                case 1:
                    schedulePage = (SchedulePage) mo15789a.mo16093q(serialDescriptor, 1, SchedulePage$$serializer.INSTANCE, schedulePage);
                    i8 |= 2;
                    break;
                case 2:
                    page2 = (Page) mo15789a.mo16093q(serialDescriptor, 2, Page$$serializer.INSTANCE, page2);
                    i8 |= 4;
                    break;
                case 3:
                    page3 = (Page) mo15789a.mo16093q(serialDescriptor, 3, Page$$serializer.INSTANCE, page3);
                    i8 |= 8;
                    break;
                case 4:
                    page4 = (Page) mo15789a.mo16093q(serialDescriptor, 4, Page$$serializer.INSTANCE, page4);
                    i8 |= 16;
                    break;
                case 5:
                    page5 = (Page) mo15789a.mo16093q(serialDescriptor, 5, Page$$serializer.INSTANCE, page5);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new HomeCollectionsData(i8, page, schedulePage, page2, page3, page4, page5, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, HomeCollectionsData homeCollectionsData) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(homeCollectionsData, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        HomeCollectionsData.write$Self$app_mobileRelease(homeCollectionsData, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
