package p070I0;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.LinkedHashMap;
import p121O0.AbstractC3222j;
import p121O0.C3213a;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p315k0.ViewOnAttachStateChangeListenerC8968d;
import p384s.C10838r;

/* renamed from: I0.Q */
/* loaded from: classes.dex */
public final class ViewTranslationCallbackC1566Q implements ViewTranslationCallback {

    /* renamed from: a */
    public static final ViewTranslationCallbackC1566Q f5520a = new ViewTranslationCallbackC1566Q();

    public final boolean onClearTranslation(View view) {
        InterfaceC5040a interfaceC5040a;
        AbstractC5444k.m9026f(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC8968d contentCaptureManager$ui_release = ((C1660z) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f37541s = 1;
        C10838r m14993d = contentCaptureManager$ui_release.m14993d();
        Object[] objArr = m14993d.f46078c;
        long[] jArr = m14993d.f46076a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128) {
                            C3223k c3223k = ((C1596d1) objArr[(i8 << 3) + i10]).f5629a.f11631d;
                            C3235w c3235w = C3231s.f11678w;
                            LinkedHashMap linkedHashMap = c3223k.f11622m;
                            Object obj = linkedHashMap.get(c3235w);
                            if (obj == null) {
                                obj = null;
                            }
                            if (obj != null) {
                                Object obj2 = linkedHashMap.get(AbstractC3222j.f11607l);
                                C3213a c3213a = (C3213a) (obj2 != null ? obj2 : null);
                                if (c3213a != null && (interfaceC5040a = (InterfaceC5040a) c3213a.f11579b) != null) {
                                }
                            }
                        }
                        j8 >>= 8;
                    }
                    if (i9 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                }
                i8++;
            }
        }
        return true;
    }

    public final boolean onHideTranslation(View view) {
        InterfaceC5042c interfaceC5042c;
        AbstractC5444k.m9026f(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC8968d contentCaptureManager$ui_release = ((C1660z) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f37541s = 1;
        C10838r m14993d = contentCaptureManager$ui_release.m14993d();
        Object[] objArr = m14993d.f46078c;
        long[] jArr = m14993d.f46076a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128) {
                            C3223k c3223k = ((C1596d1) objArr[(i8 << 3) + i10]).f5629a.f11631d;
                            C3235w c3235w = C3231s.f11678w;
                            LinkedHashMap linkedHashMap = c3223k.f11622m;
                            Object obj = linkedHashMap.get(c3235w);
                            if (obj == null) {
                                obj = null;
                            }
                            if (AbstractC5444k.m9023c(obj, Boolean.TRUE)) {
                                Object obj2 = linkedHashMap.get(AbstractC3222j.f11606k);
                                C3213a c3213a = (C3213a) (obj2 != null ? obj2 : null);
                                if (c3213a != null && (interfaceC5042c = (InterfaceC5042c) c3213a.f11579b) != null) {
                                }
                            }
                        }
                        j8 >>= 8;
                    }
                    if (i9 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                }
                i8++;
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        InterfaceC5042c interfaceC5042c;
        AbstractC5444k.m9026f(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        ViewOnAttachStateChangeListenerC8968d contentCaptureManager$ui_release = ((C1660z) view).getContentCaptureManager$ui_release();
        contentCaptureManager$ui_release.f37541s = 2;
        C10838r m14993d = contentCaptureManager$ui_release.m14993d();
        Object[] objArr = m14993d.f46078c;
        long[] jArr = m14993d.f46076a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i8 = 0;
        while (true) {
            long j8 = jArr[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j8) < 128) {
                        C3223k c3223k = ((C1596d1) objArr[(i8 << 3) + i10]).f5629a.f11631d;
                        C3235w c3235w = C3231s.f11678w;
                        LinkedHashMap linkedHashMap = c3223k.f11622m;
                        Object obj = linkedHashMap.get(c3235w);
                        if (obj == null) {
                            obj = null;
                        }
                        if (AbstractC5444k.m9023c(obj, Boolean.FALSE)) {
                            Object obj2 = linkedHashMap.get(AbstractC3222j.f11606k);
                            C3213a c3213a = (C3213a) (obj2 != null ? obj2 : null);
                            if (c3213a != null && (interfaceC5042c = (InterfaceC5042c) c3213a.f11579b) != null) {
                            }
                        }
                    }
                    j8 >>= 8;
                }
                if (i9 != 8) {
                    return true;
                }
            }
            if (i8 == length) {
                return true;
            }
            i8++;
        }
    }
}
