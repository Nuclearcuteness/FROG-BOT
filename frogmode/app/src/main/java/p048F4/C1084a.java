package p048F4;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.anilili.data.model.MediaListGroup;
import com.anilili.data.model.MediaListTypeOptionsSnapshot;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.StudioPage;
import com.anilili.data.model.SubtitleItem;
import com.anilili.data.model.WatchedFilter;
import java.util.List;
import kotlinx.serialization.KSerializer;
import org.chromium.net.UrlRequest;
import p041E6.C0913l;
import p091K4.C2028C6;
import p091K4.C2087G9;
import p091K4.C2112I6;
import p091K4.C2129J9;
import p091K4.C2154L6;
import p091K4.C2184N8;
import p091K4.C2466i4;
import p091K4.C2506l2;
import p091K4.C2524m6;
import p091K4.C2533n1;
import p091K4.C2608s6;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p414v7.C11561E;
import p414v7.C11563G;
import p414v7.C11588d;
import p414v7.C11589d0;
import p423w7.C11851h;
import p442z0.AbstractC12295c;

/* renamed from: F4.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1084a implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f3839m;

    public /* synthetic */ C1084a(int i8) {
        this.f3839m = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        KSerializer _childSerializers$_anonymous_;
        KSerializer _childSerializers$_anonymous_2;
        KSerializer _childSerializers$_anonymous_3;
        KSerializer _childSerializers$_anonymous_4;
        KSerializer _childSerializers$_anonymous_$1;
        KSerializer _childSerializers$_anonymous_5;
        KSerializer _childSerializers$_anonymous_6;
        KSerializer _init_$_anonymous_;
        Object m7903z;
        boolean isHardwareAccelerated;
        switch (this.f3839m) {
            case 0:
                _childSerializers$_anonymous_ = MediaListGroup._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_;
            case 1:
                _childSerializers$_anonymous_2 = MediaListTypeOptionsSnapshot._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_2;
            case 2:
                _childSerializers$_anonymous_3 = MediaPage._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_3;
            case 3:
                _childSerializers$_anonymous_4 = ProviderData._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_4;
            case 4:
                _childSerializers$_anonymous_$1 = ProviderData._childSerializers$_anonymous_$1();
                return _childSerializers$_anonymous_$1;
            case 5:
                _childSerializers$_anonymous_5 = StudioPage._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_5;
            case 6:
                _childSerializers$_anonymous_6 = SubtitleItem._childSerializers$_anonymous_();
                return _childSerializers$_anonymous_6;
            case 7:
                _init_$_anonymous_ = WatchedFilter._init_$_anonymous_();
                return _init_$_anonymous_;
            case 8:
                return new C11588d(C11589d0.f49223a, 0);
            case 9:
                return new C11588d(C2533n1.INSTANCE, 0);
            case 10:
                return new C11588d(C11561E.f49173a, 0);
            case 11:
                return new C11588d(C11561E.f49173a, 0);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return new C11563G(C11589d0.f49223a, C2506l2.INSTANCE);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return new C11588d(C11589d0.f49223a, 0);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return (List) C2466i4.f8935i.getValue();
            case AbstractC12295c.f51960e /* 15 */:
                return new C11563G(C11589d0.f49223a, new C11588d(C11561E.f49173a, 0));
            case 16:
                boolean z8 = false;
                if (Build.VERSION.SDK_INT >= 29) {
                    try {
                        MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                        AbstractC5444k.m9027g(codecInfos, "getCodecInfos(...)");
                        int length = codecInfos.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length) {
                                MediaCodecInfo mediaCodecInfo = codecInfos[i8];
                                if (!mediaCodecInfo.isEncoder()) {
                                    isHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                                    if (isHardwareAccelerated) {
                                        String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                                        AbstractC5444k.m9027g(supportedTypes, "getSupportedTypes(...)");
                                        for (String str : supportedTypes) {
                                            if (AbstractC7056w.m12384B0(str, "video/av01", true)) {
                                                z8 = true;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i8++;
                            }
                        }
                        m7903z = Boolean.valueOf(z8);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    Object obj = Boolean.FALSE;
                    if (m7903z instanceof C0913l) {
                        m7903z = obj;
                    }
                    z8 = ((Boolean) m7903z).booleanValue();
                }
                return Boolean.valueOf(z8);
            case 17:
                return new C11588d(C11589d0.f49223a, 0);
            case 18:
                C11589d0 c11589d0 = C11589d0.f49223a;
                return new C11563G(c11589d0, c11589d0);
            case 19:
                return new C11588d(C2524m6.INSTANCE, 0);
            case 20:
                return new C11588d(C2608s6.INSTANCE, 0);
            case 21:
                return new C11588d(C2112I6.INSTANCE, 0);
            case 22:
                return new C11588d(C2154L6.INSTANCE, 0);
            case 23:
                return new C11588d(C2028C6.INSTANCE, 0);
            case 24:
                C11589d0 c11589d02 = C11589d0.f49223a;
                return new C11563G(c11589d02, c11589d02);
            case 25:
                return new C11563G(C11589d0.f49223a, new C11588d(C11851h.f50150a, 0));
            case 26:
                return new C11588d(C2184N8.INSTANCE, 0);
            case 27:
                return new C11588d(C11589d0.f49223a, 0);
            case 28:
                return new C11588d(C2129J9.INSTANCE, 0);
            default:
                return new C11588d(C2087G9.INSTANCE, 0);
        }
    }
}
