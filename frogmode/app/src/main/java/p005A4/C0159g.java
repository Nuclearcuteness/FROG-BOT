package p005A4;

import com.anilili.data.model.AiringCountPage;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.DiscoverOptions;
import com.anilili.data.model.DiscoverOptionsData;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.FavouriteAnimeConnection;
import com.anilili.data.model.GqlAiringCountsResponse;
import com.anilili.data.model.MediaListCollection;
import kotlinx.serialization.KSerializer;
import org.chromium.net.UrlRequest;
import p015B6.AbstractC0369g;
import p015B6.C0378p;
import p015B6.C0384v;
import p039E4.C0823a;
import p039E4.C0840i0;
import p039E4.C0850n0;
import p039E4.C0864z;
import p053G0.C1183h;
import p186V6.InterfaceC5040a;
import p359p0.AbstractC10513V;
import p414v7.C11561E;
import p414v7.C11563G;
import p414v7.C11588d;
import p414v7.C11589d0;
import p442z0.AbstractC12295c;

/* renamed from: A4.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0159g implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f571m;

    public /* synthetic */ C0159g(int i8) {
        this.f571m = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        KSerializer _childSerializers$_anonymous_;
        KSerializer _childSerializers$_anonymous_2;
        KSerializer _childSerializers$_anonymous_$2;
        KSerializer _childSerializers$_anonymous_$3;
        KSerializer _childSerializers$_anonymous_$4;
        KSerializer _childSerializers$_anonymous_$5;
        KSerializer _childSerializers$_anonymous_3;
        KSerializer _childSerializers$_anonymous_$0;
        KSerializer _childSerializers$_anonymous_4;
        KSerializer _childSerializers$_anonymous_$02;
        KSerializer _childSerializers$_anonymous_5;
        KSerializer _childSerializers$_anonymous_6;
        KSerializer _childSerializers$_anonymous_7;
        KSerializer _childSerializers$_anonymous_8;
        switch (this.f571m) {
            case 0:
                return new C11588d(C0850n0.INSTANCE, 0);
            case 1:
                return new C11588d(C0864z.INSTANCE, 0);
            case 2:
                return new C11588d(C11589d0.f49223a, 0);
            case 3:
                return new C11588d(C0823a.INSTANCE, 0);
            case 4:
                return new C11588d(C0840i0.INSTANCE, 0);
            case 5:
                return new C11588d(C11589d0.f49223a, 0);
            case 6:
                return AbstractC10513V.m16898h();
            case 7:
                C1183h c1183h = AbstractC0369g.f1278a;
                return null;
            case 8:
                return new C0384v(10);
            case 9:
                return C0378p.f1291f;
            case 10:
                return new C0384v(3);
            case 11:
                return new C11588d(C0850n0.INSTANCE, 0);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C11588d(C11589d0.f49223a, 0);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return new C11588d(C11589d0.f49223a, 0);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return new C11563G(C11589d0.f49223a, new C11588d(C11561E.f49173a, 0));
            case AbstractC12295c.f51960e /* 15 */:
                return new C11563G(C11589d0.f49223a, new C11588d(C11561E.f49173a, 0));
            case 16:
                _childSerializers$_anonymous_ = AiringCountPage._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            case 17:
                _childSerializers$_anonymous_2 = DiscoverFilters._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_2;
            case 18:
                _childSerializers$_anonymous_$2 = DiscoverFilters._childSerializers$_anonymous_$2();
                return _childSerializers$_anonymous_$2;
            case 19:
                _childSerializers$_anonymous_$3 = DiscoverFilters._childSerializers$_anonymous_$3();
                return _childSerializers$_anonymous_$3;
            case 20:
                _childSerializers$_anonymous_$4 = DiscoverFilters._childSerializers$_anonymous_$4();
                return _childSerializers$_anonymous_$4;
            case 21:
                _childSerializers$_anonymous_$5 = DiscoverFilters._childSerializers$_anonymous_$5();
                return _childSerializers$_anonymous_$5;
            case 22:
                _childSerializers$_anonymous_3 = DiscoverOptions._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_3;
            case 23:
                _childSerializers$_anonymous_$0 = DiscoverOptions._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$0;
            case 24:
                _childSerializers$_anonymous_4 = DiscoverOptionsData._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_4;
            case 25:
                _childSerializers$_anonymous_$02 = DiscoverOptionsData._childSerializers$_anonymous_$0();
                return _childSerializers$_anonymous_$02;
            case 26:
                _childSerializers$_anonymous_5 = EpisodesResult._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_5;
            case 27:
                _childSerializers$_anonymous_6 = FavouriteAnimeConnection._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_6;
            case 28:
                _childSerializers$_anonymous_7 = GqlAiringCountsResponse._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_7;
            default:
                _childSerializers$_anonymous_8 = MediaListCollection._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_8;
        }
    }
}
