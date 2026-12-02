package p315k0;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;
import java.util.function.Consumer;
import p070I0.C1596d1;
import p121O0.AbstractC3222j;
import p121O0.C3213a;
import p121O0.C3228p;
import p121O0.C3231s;
import p129P.AbstractC3488b;
import p137Q0.C3625f;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p270f2.RunnableC7125f0;
import p288h2.AbstractC7551l;

/* renamed from: k0.b */
/* loaded from: classes3.dex */
public final class C8966b {

    /* renamed from: a */
    public static final C8966b f37526a = new C8966b();

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r0 = r0.getValue("android:text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        r0 = r0.getText();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m14989a(ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C1596d1 c1596d1;
        C3228p c3228p;
        InterfaceC5042c interfaceC5042c;
        int i8 = 0;
        while (i8 < longSparseArray.size()) {
            int i9 = i8 + 1;
            long keyAt = longSparseArray.keyAt(i8);
            ViewTranslationResponse m13134m = AbstractC7551l.m13134m(longSparseArray.get(keyAt));
            if (m13134m != null && value != null && text != null && (c1596d1 = (C1596d1) viewOnAttachStateChangeListenerC8968d.m14993d().m17424f((int) keyAt)) != null && (c3228p = c1596d1.f5629a) != null) {
                Object obj = c3228p.f11631d.f11622m.get(AbstractC3222j.f11605j);
                if (obj == null) {
                    obj = null;
                }
                C3213a c3213a = (C3213a) obj;
                if (c3213a != null && (interfaceC5042c = (InterfaceC5042c) c3213a.f11579b) != null) {
                }
            }
            i8 = i9;
        }
    }

    /* renamed from: b */
    public final void m14990b(ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        C3228p c3228p;
        AutofillId autofillId;
        String m6361B;
        TranslationRequestValue forText;
        ViewTranslationRequest build;
        for (long j8 : jArr) {
            C1596d1 c1596d1 = (C1596d1) viewOnAttachStateChangeListenerC8968d.m14993d().m17424f((int) j8);
            if (c1596d1 != null && (c3228p = c1596d1.f5629a) != null) {
                AbstractC7551l.m13135n();
                autofillId = viewOnAttachStateChangeListenerC8968d.f37535m.getAutofillId();
                ViewTranslationRequest.Builder m13132k = AbstractC7551l.m13132k(autofillId, c3228p.f11634g);
                Object obj = c3228p.f11631d.f11622m.get(C3231s.f11676u);
                if (obj == null) {
                    obj = null;
                }
                List list = (List) obj;
                if (list != null && (m6361B = AbstractC3488b.m6361B(list, "\n", null, 62)) != null) {
                    forText = TranslationRequestValue.forText(new C3625f(m6361B, null, 6));
                    m13132k.setValue("android:text", forText);
                    build = m13132k.build();
                    consumer.m14499q(build);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m14991c(ViewOnAttachStateChangeListenerC8968d viewOnAttachStateChangeListenerC8968d, LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (AbstractC5444k.m9023c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            m14989a(viewOnAttachStateChangeListenerC8968d, longSparseArray);
        } else {
            viewOnAttachStateChangeListenerC8968d.f37535m.post(new RunnableC7125f0(viewOnAttachStateChangeListenerC8968d, 12, longSparseArray));
        }
    }
}
