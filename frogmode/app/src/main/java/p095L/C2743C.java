package p095L;

import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p017C.C0399L;
import p020C2.C0445e;
import p028D1.C0539k;
import p041E6.EnumC0909h;
import p070I0.InterfaceC1614j1;
import p078J.C1860h0;
import p086K.AbstractC1972e;
import p112N.C3117N;
import p137Q0.C3616L;
import p189W0.C5176B;
import p189W0.C5200n;
import p195W6.AbstractC5445l;
import p360p1.AbstractC10551a;
import p409v1.AbstractC11450c;
import p409v1.AbstractC11451d;
import p442z0.AbstractC12295c;

/* renamed from: L.C */
/* loaded from: classes3.dex */
public final class C2743C {

    /* renamed from: a */
    public final View f9729a;

    /* renamed from: b */
    public final C2770w f9730b;

    /* renamed from: e */
    public C1860h0 f9733e;

    /* renamed from: f */
    public C3117N f9734f;

    /* renamed from: g */
    public InterfaceC1614j1 f9735g;

    /* renamed from: l */
    public Rect f9740l;

    /* renamed from: m */
    public final C2773z f9741m;

    /* renamed from: c */
    public AbstractC5445l f9731c = C2748a.f9755p;

    /* renamed from: d */
    public AbstractC5445l f9732d = C2748a.f9756q;

    /* renamed from: h */
    public C5176B f9736h = new C5176B("", C3616L.f13119b, 4);

    /* renamed from: i */
    public C5200n f9737i = C5200n.f20940g;

    /* renamed from: j */
    public final ArrayList f9738j = new ArrayList();

    /* renamed from: k */
    public final Object f9739k = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0399L(10, this));

    public C2743C(View view, C2751d c2751d, C2770w c2770w) {
        this.f9729a = view;
        this.f9730b = c2770w;
        this.f9741m = new C2773z(c2751d, c2770w);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0043  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnectionC2745E m4924a(EditorInfo editorInfo) {
        int i8;
        int i9;
        int i10;
        int i11;
        C5176B c5176b = this.f9736h;
        String str = c5176b.f20867a.f13147m;
        C5200n c5200n = this.f9737i;
        int i12 = c5200n.f20945e;
        boolean z8 = c5200n.f20941a;
        if (i12 != 1) {
            if (i12 == 0) {
                i8 = 1;
            } else if (i12 == 2) {
                i8 = 2;
            } else if (i12 == 6) {
                i8 = 5;
            } else if (i12 == 5) {
                i8 = 7;
            } else if (i12 == 3) {
                i8 = 3;
            } else if (i12 == 4) {
                i8 = 4;
            } else {
                if (i12 != 7) {
                    throw new IllegalStateException("invalid ImeAction");
                }
                i8 = 6;
            }
            editorInfo.imeOptions = i8;
            if (Build.VERSION.SDK_INT >= 24) {
            }
            i9 = c5200n.f20944d;
            if (i9 != 1) {
            }
            i10 = 1;
            editorInfo.inputType = i10;
            if (!z8) {
            }
            i11 = editorInfo.inputType;
            if ((i11 & 1) == 1) {
            }
            int i13 = C3616L.f13120c;
            long j8 = c5176b.f20868b;
            editorInfo.initialSelStart = (int) (j8 >> 32);
            editorInfo.initialSelEnd = (int) (j8 & 4294967295L);
            AbstractC11451d.m18683a(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (AbstractC1972e.f7121a) {
            }
            if (AbstractC10551a.m17070a()) {
            }
            if (editorInfo.extras == null) {
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
            C2741A c2741a = AbstractC2742B.f9728a;
            if (C0539k.m1336c()) {
            }
            InputConnectionC2745E inputConnectionC2745E = new InputConnectionC2745E(this.f9736h, new C0445e(17, this), this.f9737i.f20943c, this.f9733e, this.f9734f, this.f9735g);
            this.f9738j.add(new WeakReference(inputConnectionC2745E));
            return inputConnectionC2745E;
        }
        if (!z8) {
            i8 = 0;
            editorInfo.imeOptions = i8;
            if (Build.VERSION.SDK_INT >= 24) {
                C2744D.f9742a.m4925a(editorInfo, c5200n.f20946f);
            }
            i9 = c5200n.f20944d;
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 == 3) {
                        i10 = 2;
                    } else if (i9 == 4) {
                        i10 = 3;
                    } else if (i9 == 5) {
                        i10 = 17;
                    } else if (i9 == 6) {
                        i10 = 33;
                    } else if (i9 == 7) {
                        i10 = 129;
                    } else if (i9 == 8) {
                        i10 = 18;
                    } else {
                        if (i9 != 9) {
                            throw new IllegalStateException("Invalid Keyboard Type");
                        }
                        i10 = 8194;
                    }
                    editorInfo.inputType = i10;
                    if (!z8 && (i10 & 1) == 1) {
                        editorInfo.inputType = i10 | 131072;
                        if (c5200n.f20945e == 1) {
                            editorInfo.imeOptions |= 1073741824;
                        }
                    }
                    i11 = editorInfo.inputType;
                    if ((i11 & 1) == 1) {
                        int i14 = c5200n.f20942b;
                        if (i14 == 1) {
                            editorInfo.inputType = i11 | 4096;
                        } else if (i14 == 2) {
                            editorInfo.inputType = i11 | 8192;
                        } else if (i14 == 3) {
                            editorInfo.inputType = i11 | 16384;
                        }
                        if (c5200n.f20943c) {
                            editorInfo.inputType |= 32768;
                        }
                    }
                    int i132 = C3616L.f13120c;
                    long j82 = c5176b.f20868b;
                    editorInfo.initialSelStart = (int) (j82 >> 32);
                    editorInfo.initialSelEnd = (int) (j82 & 4294967295L);
                    AbstractC11451d.m18683a(editorInfo, str);
                    editorInfo.imeOptions |= 33554432;
                    if (AbstractC1972e.f7121a || i9 == 7 || i9 == 8) {
                        if (AbstractC10551a.m17070a()) {
                            AbstractC11450c.m18682a(editorInfo, false);
                        }
                        if (editorInfo.extras == null) {
                            editorInfo.extras = new Bundle();
                        }
                        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
                    } else {
                        if (AbstractC10551a.m17070a()) {
                            AbstractC11450c.m18682a(editorInfo, true);
                        }
                        if (editorInfo.extras == null) {
                            editorInfo.extras = new Bundle();
                        }
                        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
                        C2764q.f9792a.m4966a(editorInfo);
                    }
                    C2741A c2741a2 = AbstractC2742B.f9728a;
                    if (C0539k.m1336c()) {
                        C0539k.m1335a().m1342h(editorInfo);
                    }
                    InputConnectionC2745E inputConnectionC2745E2 = new InputConnectionC2745E(this.f9736h, new C0445e(17, this), this.f9737i.f20943c, this.f9733e, this.f9734f, this.f9735g);
                    this.f9738j.add(new WeakReference(inputConnectionC2745E2));
                    return inputConnectionC2745E2;
                }
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            }
            i10 = 1;
            editorInfo.inputType = i10;
            if (!z8) {
                editorInfo.inputType = i10 | 131072;
                if (c5200n.f20945e == 1) {
                }
            }
            i11 = editorInfo.inputType;
            if ((i11 & 1) == 1) {
            }
            int i1322 = C3616L.f13120c;
            long j822 = c5176b.f20868b;
            editorInfo.initialSelStart = (int) (j822 >> 32);
            editorInfo.initialSelEnd = (int) (j822 & 4294967295L);
            AbstractC11451d.m18683a(editorInfo, str);
            editorInfo.imeOptions |= 33554432;
            if (AbstractC1972e.f7121a) {
            }
            if (AbstractC10551a.m17070a()) {
            }
            if (editorInfo.extras == null) {
            }
            editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
            C2741A c2741a22 = AbstractC2742B.f9728a;
            if (C0539k.m1336c()) {
            }
            InputConnectionC2745E inputConnectionC2745E22 = new InputConnectionC2745E(this.f9736h, new C0445e(17, this), this.f9737i.f20943c, this.f9733e, this.f9734f, this.f9735g);
            this.f9738j.add(new WeakReference(inputConnectionC2745E22));
            return inputConnectionC2745E22;
        }
        i8 = 6;
        editorInfo.imeOptions = i8;
        if (Build.VERSION.SDK_INT >= 24) {
        }
        i9 = c5200n.f20944d;
        if (i9 != 1) {
        }
        i10 = 1;
        editorInfo.inputType = i10;
        if (!z8) {
        }
        i11 = editorInfo.inputType;
        if ((i11 & 1) == 1) {
        }
        int i13222 = C3616L.f13120c;
        long j8222 = c5176b.f20868b;
        editorInfo.initialSelStart = (int) (j8222 >> 32);
        editorInfo.initialSelEnd = (int) (j8222 & 4294967295L);
        AbstractC11451d.m18683a(editorInfo, str);
        editorInfo.imeOptions |= 33554432;
        if (AbstractC1972e.f7121a) {
        }
        if (AbstractC10551a.m17070a()) {
        }
        if (editorInfo.extras == null) {
        }
        editorInfo.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", false);
        C2741A c2741a222 = AbstractC2742B.f9728a;
        if (C0539k.m1336c()) {
        }
        InputConnectionC2745E inputConnectionC2745E222 = new InputConnectionC2745E(this.f9736h, new C0445e(17, this), this.f9737i.f20943c, this.f9733e, this.f9734f, this.f9735g);
        this.f9738j.add(new WeakReference(inputConnectionC2745E222));
        return inputConnectionC2745E222;
    }
}
