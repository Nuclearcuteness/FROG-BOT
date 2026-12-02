package p279g2;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import org.chromium.net.UrlRequest;
import p026D.C0493a;
import p172U1.C4681d;
import p181V1.AbstractC4878a;
import p181V1.C4880c;
import p244c1.AbstractC6456k;
import p292h6.InterfaceC7622h;

/* renamed from: g2.e */
/* loaded from: classes3.dex */
public final class C7432e {

    /* renamed from: a */
    public final InterfaceC7622h f30564a;

    /* renamed from: b */
    public final Handler f30565b;

    /* renamed from: c */
    public C7410L f30566c;

    /* renamed from: d */
    public C4681d f30567d;

    /* renamed from: f */
    public int f30569f;

    /* renamed from: h */
    public C4880c f30571h;

    /* renamed from: g */
    public float f30570g = 1.0f;

    /* renamed from: e */
    public int f30568e = 0;

    public C7432e(Context context, Looper looper, C7410L c7410l) {
        this.f30564a = AbstractC6456k.m11134q(new C7430d(context, 0));
        this.f30566c = c7410l;
        this.f30565b = new Handler(looper);
    }

    /* renamed from: a */
    public final void m12925a() {
        int i8 = this.f30568e;
        if (i8 == 1 || i8 == 0 || this.f30571h == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f30564a.get();
        C4880c c4880c = this.f30571h;
        if (Build.VERSION.SDK_INT < 26) {
            audioManager.abandonAudioFocus(c4880c.f19488b);
            return;
        }
        Object obj = c4880c.f19492f;
        obj.getClass();
        audioManager.abandonAudioFocusRequest(AbstractC4878a.m8054n(obj));
    }

    /* renamed from: b */
    public final void m12926b(int i8) {
        C7410L c7410l = this.f30566c;
        if (c7410l != null) {
            c7410l.f30469t.m9242b(33, i8, 0).m9239b();
        }
    }

    /* renamed from: c */
    public final void m12927c(int i8) {
        if (this.f30568e == i8) {
            return;
        }
        this.f30568e = i8;
        float f8 = i8 == 4 ? 0.2f : 1.0f;
        if (this.f30570g == f8) {
            return;
        }
        this.f30570g = f8;
        C7410L c7410l = this.f30566c;
        if (c7410l != null) {
            c7410l.f30469t.m9247h(34);
        }
    }

    /* renamed from: d */
    public final int m12928d(int i8, boolean z8) {
        int i9;
        int requestAudioFocus;
        C0493a c0493a;
        int i10 = 0;
        if (i8 == 1 || (i9 = this.f30569f) != 1) {
            m12925a();
            m12927c(0);
            return 1;
        }
        if (!z8) {
            int i11 = this.f30568e;
            if (i11 == 1) {
                return -1;
            }
            if (i11 == 3) {
                return 0;
            }
        } else if (this.f30568e != 2) {
            C4880c c4880c = this.f30571h;
            if (c4880c == null) {
                if (c4880c == null) {
                    c0493a = new C0493a();
                    c0493a.f1758o = C4681d.f18301h;
                    c0493a.f1756m = i9;
                } else {
                    C0493a c0493a2 = new C0493a();
                    c0493a2.f1756m = c4880c.f19487a;
                    c0493a2.f1758o = c4880c.f19490d;
                    c0493a2.f1757n = c4880c.f19491e;
                    c0493a = c0493a2;
                }
                C4681d c4681d = this.f30567d;
                boolean z9 = c4681d != null && c4681d.f18308a == 1;
                c4681d.getClass();
                c0493a.f1758o = c4681d;
                c0493a.f1757n = z9;
                C7428c c7428c = new C7428c(0, this);
                Handler handler = this.f30565b;
                handler.getClass();
                this.f30571h = new C4880c(c0493a.f1756m, c7428c, handler, (C4681d) c0493a.f1758o, c0493a.f1757n);
            }
            AudioManager audioManager = (AudioManager) this.f30564a.get();
            C4880c c4880c2 = this.f30571h;
            if (Build.VERSION.SDK_INT >= 26) {
                Object obj = c4880c2.f19492f;
                obj.getClass();
                requestAudioFocus = audioManager.requestAudioFocus(AbstractC4878a.m8054n(obj));
            } else {
                AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = c4880c2.f19488b;
                C4681d c4681d2 = c4880c2.f19490d;
                if ((c4681d2.f18309b & 1) != 1) {
                    switch (c4681d2.f18310c) {
                        case 2:
                            break;
                        case 3:
                            i10 = 8;
                            break;
                        case 4:
                            i10 = 4;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i10 = 5;
                            break;
                        case 6:
                            i10 = 2;
                            break;
                        case 11:
                            i10 = 10;
                            break;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        default:
                            i10 = 3;
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            break;
                    }
                    requestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, i10, c4880c2.f19487a);
                }
                i10 = 1;
                requestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, i10, c4880c2.f19487a);
            }
            if (requestAudioFocus == 1) {
                m12927c(2);
                return 1;
            }
            m12927c(1);
            return -1;
        }
        return 1;
    }
}
