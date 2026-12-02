package p228a5;

import android.content.Context;
import android.os.Build;
import com.anilili.data.model.AiringSchedule;
import java.util.Set;
import p041E6.C0900B;
import p082J4.AbstractC1925s;
import p125O4.C3306O;
import p125O4.C3355a1;
import p125O4.InterfaceC3294L;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p260e.C6922j;
import p316k1.AbstractC8970b;
import p423w7.C11862s;

/* renamed from: a5.T */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5957T implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f23587m;

    /* renamed from: n */
    public final /* synthetic */ Context f23588n;

    /* renamed from: o */
    public final /* synthetic */ C6922j f23589o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f23590p;

    public /* synthetic */ C5957T(Context context, C6922j c6922j, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f23587m = i8;
        this.f23588n = context;
        this.f23589o = c6922j;
        this.f23590p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C6922j c6922j = this.f23589o;
        InterfaceC5122Z interfaceC5122Z = this.f23590p;
        Context context = this.f23588n;
        switch (this.f23587m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "downloadId");
                InterfaceC3294L m5880b = C3306O.f11891a.m5880b(context);
                if (C3306O.m5871i(m5880b) && !C3306O.m5868e(context, m5880b)) {
                    interfaceC5122Z.setValue(str);
                    c6922j.m12217t0("android.permission.WRITE_EXTERNAL_STORAGE");
                    break;
                } else {
                    C3355a1.f12085a.m5987n(context, str, false);
                    break;
                }
                break;
            default:
                AiringSchedule airingSchedule = (AiringSchedule) obj;
                AbstractC5444k.m9028h(airingSchedule, "item");
                C11862s c11862s = AbstractC1925s.f6954a;
                if (!((Set) AbstractC1925s.f6957d.getValue()).contains(AbstractC1925s.m3965b(airingSchedule)) && Build.VERSION.SDK_INT >= 33 && AbstractC8970b.m15025j(context, "android.permission.POST_NOTIFICATIONS") != 0) {
                    interfaceC5122Z.setValue(airingSchedule);
                    c6922j.m12217t0("android.permission.POST_NOTIFICATIONS");
                    break;
                } else {
                    AbstractC1925s.m3969f(airingSchedule);
                    break;
                }
                break;
        }
        return c0900b;
    }
}
