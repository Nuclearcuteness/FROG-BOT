package p158S3;

import p149R3.AbstractC3753a;
import p194W5.AbstractC5427e;

/* renamed from: S3.i */
/* loaded from: classes3.dex */
public final class C4050i extends C4043b {

    /* renamed from: e */
    public final /* synthetic */ int f14828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4050i(String str, int i8, String str2) {
        super(str, 2, str2);
        this.f14828e = i8;
    }

    @Override // p158S3.AbstractC4044c
    /* renamed from: b */
    public final boolean mo7213b() {
        switch (this.f14828e) {
            case 0:
                if (!super.mo7213b() || !AbstractC5427e.m8892D("MULTI_PROCESS")) {
                    return false;
                }
                boolean z8 = AbstractC3753a.f13566a;
                if (AbstractC4051j.f14829a.mo7213b()) {
                    return AbstractC4052k.f14833a.getStatics().isMultiProcessEnabled();
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
            default:
                if (AbstractC5427e.m8892D("MULTI_PROFILE")) {
                    return super.mo7213b();
                }
                return false;
        }
    }
}
