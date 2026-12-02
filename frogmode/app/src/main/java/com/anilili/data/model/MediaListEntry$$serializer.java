package com.anilili.data.model;

import java.util.List;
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
import p414v7.C11594g;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

@InterfaceC0904c
/* loaded from: classes3.dex */
public /* synthetic */ class MediaListEntry$$serializer implements InterfaceC11625z {
    public static final int $stable;
    public static final MediaListEntry$$serializer INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        MediaListEntry$$serializer mediaListEntry$$serializer = new MediaListEntry$$serializer();
        INSTANCE = mediaListEntry$$serializer;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.model.MediaListEntry", mediaListEntry$$serializer, 8);
        c11574s.m18855m("id", true);
        c11574s.m18855m("progress", true);
        c11574s.m18855m("score", true);
        c11574s.m18855m("status", true);
        c11574s.m18855m("updatedAt", true);
        c11574s.m18855m("media", true);
        c11574s.m18855m("hiddenFromStatusLists", true);
        c11574s.m18855m("customLists", true);
        descriptor = c11574s;
    }

    private MediaListEntry$$serializer() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        KSerializer m16126e0 = AbstractC10108l.m16126e0(C11589d0.f49223a);
        KSerializer m16126e02 = AbstractC10108l.m16126e0(Media$$serializer.INSTANCE);
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11561e, c11561e, C11616r.f49266a, m16126e0, C11567K.f49184a, m16126e02, C11594g.f49231a, CustomListNamesSerializer.INSTANCE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final MediaListEntry deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Media media = null;
        String str = null;
        double d8 = 0.0d;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z9 = false;
        List list = null;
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
                    i10 = mo15789a.mo16096w(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    d8 = mo15789a.mo16094s(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str);
                    i8 |= 8;
                    break;
                case 4:
                    j8 = mo15789a.mo16091o(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    media = (Media) mo15789a.mo16093q(serialDescriptor, 5, Media$$serializer.INSTANCE, media);
                    i8 |= 32;
                    break;
                case 6:
                    z9 = mo15789a.mo16088f(serialDescriptor, 6);
                    i8 |= 64;
                    break;
                case 7:
                    list = (List) mo15789a.mo16095u(serialDescriptor, 7, CustomListNamesSerializer.INSTANCE, list);
                    i8 |= 128;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new MediaListEntry(i8, i9, i10, d8, str, j8, media, z9, list, (AbstractC11581Z) null);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, MediaListEntry mediaListEntry) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(mediaListEntry, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        MediaListEntry.write$Self$app_mobileRelease(mediaListEntry, mo15800a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
