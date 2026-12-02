package p158S3;

import android.os.Build;

/* renamed from: S3.b */
/* loaded from: classes3.dex */
public class C4043b extends AbstractC4044c {

    /* renamed from: d */
    public final /* synthetic */ int f14820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4043b(String str, int i8, String str2) {
        super(str, str2);
        this.f14820d = i8;
    }

    @Override // p158S3.AbstractC4044c
    /* renamed from: a */
    public final boolean mo7212a() {
        switch (this.f14820d) {
            case 0:
                if (Build.VERSION.SDK_INT >= 23) {
                }
                break;
            case 1:
                if (Build.VERSION.SDK_INT >= 24) {
                }
                break;
            case 2:
                break;
            case 3:
                if (Build.VERSION.SDK_INT >= 26) {
                }
                break;
            case 4:
                if (Build.VERSION.SDK_INT >= 27) {
                }
                break;
            case 5:
                if (Build.VERSION.SDK_INT >= 28) {
                }
                break;
            default:
                if (Build.VERSION.SDK_INT >= 29) {
                }
                break;
        }
        return false;
    }
}
