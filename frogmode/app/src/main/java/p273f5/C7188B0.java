package p273f5;

import android.content.Context;
import java.io.File;
import p005A4.C0164l;
import p005A4.C0170r;
import p041E6.C0900B;
import p041E6.C0913l;
import p117N4.C3172c;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p167T4.EnumC4526A;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p260e.C6922j;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: f5.B0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7188B0 extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f28923A;

    /* renamed from: u */
    public final /* synthetic */ Context f28924u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC7631D f28925v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f28926w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f28927x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f28928y;

    /* renamed from: z */
    public final /* synthetic */ C6922j f28929z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7188B0(Context context, InterfaceC7631D interfaceC7631D, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C6922j c6922j, C5136g0 c5136g04) {
        super(0, AbstractC5443j.class, "restoreFromBackup", "SettingsScreen$restoreFromBackup(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/activity/compose/ManagedActivityResultLauncher;Landroidx/compose/runtime/MutableState;)V", 0);
        this.f28924u = context;
        this.f28925v = interfaceC7631D;
        this.f28926w = c5136g0;
        this.f28927x = c5136g02;
        this.f28928y = c5136g03;
        this.f28929z = c6922j;
        this.f28923A = c5136g04;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Object m7903z;
        File file;
        C6922j c6922j = this.f28929z;
        C5136g0 c5136g0 = this.f28926w;
        boolean m12597s = AbstractC7277l1.m12597s(c5136g0);
        Object obj = C0900B.f3255a;
        if (!m12597s) {
            C5136g0 c5136g02 = this.f28927x;
            c5136g02.setValue(null);
            EnumC4526A enumC4526A = EnumC4526A.f17483p;
            C5136g0 c5136g03 = this.f28928y;
            c5136g03.setValue(enumC4526A);
            try {
                c6922j.m12217t0(new String[]{"application/json", "text/plain", "application/octet-stream", "*/*"});
                m7903z = obj;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                C0170r c0170r = C0170r.f609a;
                Context context = this.f28924u;
                File[] listFiles = C0170r.m415c(context).listFiles(new C0164l(0));
                if (listFiles == null || listFiles.length == 0) {
                    file = null;
                } else {
                    file = listFiles[0];
                    int length = listFiles.length - 1;
                    if (length != 0) {
                        long lastModified = file.lastModified();
                        if (1 <= length) {
                            int i8 = 1;
                            while (true) {
                                File file2 = listFiles[i8];
                                long lastModified2 = file2.lastModified();
                                if (lastModified < lastModified2) {
                                    file = file2;
                                    lastModified = lastModified2;
                                }
                                if (i8 == length) {
                                    break;
                                }
                                i8++;
                            }
                        }
                    }
                }
                if (file == null) {
                    c5136g03.setValue(EnumC4526A.f17482o);
                    C3172c m6791P = AbstractC3656a.m6791P(EnumC3170a.f11379K0, new Object[0], null, null, null, 14);
                    C0170r c0170r2 = C0170r.f609a;
                    c5136g02.setValue(m6791P.m5556e("Copy a backup into " + C0170r.m415c(context).getAbsolutePath() + " and try again."));
                } else {
                    AbstractC7635F.m13243x(this.f28925v, null, null, new C7259f1(c5136g0, file, this.f28923A, c5136g03, c5136g02, null), 3);
                }
            }
        }
        return obj;
    }
}
