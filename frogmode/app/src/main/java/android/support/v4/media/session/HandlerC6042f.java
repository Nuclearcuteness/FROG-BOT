package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import android.util.Pair;
import androidx.mediarouter.app.C6266p;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import org.chromium.net.UrlRequest;
import p003A2.C0052V;
import p037E2.C0733o;
import p038E3.C0753N;
import p101L5.C2967i;
import p172U1.C4670V;
import p199X1.AbstractC5622e;
import p225a2.C5886j;
import p225a2.C5897u;
import p335m2.C10120a;
import p335m2.C10121b;
import p335m2.C10138s;
import p335m2.C10139t;
import p335m2.C10145z;
import p396t3.C11057a0;
import p396t3.C11060b0;
import p403u3.C11256B;
import p403u3.C11258D;
import p403u3.C11263I;
import p403u3.C11272S;
import p403u3.C11281a0;
import p403u3.InterfaceC11289h;

/* renamed from: android.support.v4.media.session.f */
/* loaded from: classes3.dex */
public final class HandlerC6042f extends Handler {

    /* renamed from: a */
    public final /* synthetic */ int f24086a;

    /* renamed from: b */
    public boolean f24087b;

    /* renamed from: c */
    public final /* synthetic */ Object f24088c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HandlerC6042f(IBinder.DeathRecipient deathRecipient, Looper looper, int i8) {
        super(looper);
        this.f24086a = i8;
        this.f24088c = deathRecipient;
        this.f24087b = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m10009a(Message message, C10145z c10145z) {
        long j8;
        C10120a c10120a = (C10120a) message.obj;
        if (c10120a.f43316b) {
            int i8 = c10120a.f43318d + 1;
            c10120a.f43318d = i8;
            ((C10121b) this.f24088c).f43327i.getClass();
            if (i8 <= 3) {
                SystemClock.elapsedRealtime();
                SystemClock.elapsedRealtime();
                Throwable c0052v = c10145z.getCause() instanceof IOException ? (IOException) c10145z.getCause() : new C0052V(c10145z.getCause());
                C2967i c2967i = ((C10121b) this.f24088c).f43327i;
                int i9 = c10120a.f43318d;
                c2967i.getClass();
                if (!(c0052v instanceof C4670V) && !(c0052v instanceof FileNotFoundException) && !(c0052v instanceof C5897u) && !(c0052v instanceof C0733o)) {
                    int i10 = C5886j.f23163n;
                    while (c0052v != null) {
                        if (!(c0052v instanceof C5886j) || ((C5886j) c0052v).f23164m != 2008) {
                            c0052v = c0052v.getCause();
                        }
                    }
                    j8 = Math.min((i9 - 1) * 1000, 5000);
                    if (j8 != -9223372036854775807L) {
                        synchronized (this) {
                            try {
                                if (this.f24087b) {
                                    return false;
                                }
                                sendMessageDelayed(Message.obtain(message), j8);
                                return true;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                j8 = -9223372036854775807L;
                if (j8 != -9223372036854775807L) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        Throwable th;
        int mo18483d;
        InterfaceC11289h m18492a;
        int mo18484n;
        InterfaceC11289h m18492a2;
        boolean mo18485o;
        switch (this.f24086a) {
            case 0:
                if (this.f24087b) {
                    int i8 = message.what;
                    C6266p c6266p = (C6266p) this.f24088c;
                    switch (i8) {
                        case 1:
                            C6062z.m10065C(message.getData());
                            c6266p.getClass();
                            return;
                        case 2:
                            c6266p.m10664b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            c6266p.m10663a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            c6266p.getClass();
                            return;
                        case 5:
                            c6266p.getClass();
                            return;
                        case 6:
                            c6266p.getClass();
                            return;
                        case 7:
                            C6062z.m10065C((Bundle) message.obj);
                            c6266p.getClass();
                            return;
                        case 8:
                            c6266p.m10666d();
                            return;
                        case 9:
                            ((Integer) message.obj).getClass();
                            c6266p.getClass();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            c6266p.getClass();
                            return;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            ((Integer) message.obj).getClass();
                            c6266p.getClass();
                            return;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            c6266p.getClass();
                            return;
                    }
                }
                return;
            case 1:
                C10120a c10120a = (C10120a) message.obj;
                try {
                    int i9 = message.what;
                    if (i9 == 1) {
                        th = ((C10121b) this.f24088c).f43329k.m1418c((C10139t) c10120a.f43317c);
                    } else {
                        if (i9 != 2) {
                            throw new RuntimeException();
                        }
                        C10121b c10121b = (C10121b) this.f24088c;
                        th = c10121b.f43329k.m1417b(c10121b.f43330l, (C10138s) c10120a.f43317c);
                    }
                } catch (C10145z e3) {
                    boolean m10009a = m10009a(message, e3);
                    th = e3;
                    if (m10009a) {
                        return;
                    }
                } catch (Exception e8) {
                    AbstractC5622e.m9365l("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e8);
                    th = e8;
                }
                C2967i c2967i = ((C10121b) this.f24088c).f43327i;
                long j8 = c10120a.f43315a;
                c2967i.getClass();
                synchronized (this) {
                    try {
                        if (!this.f24087b) {
                            ((C10121b) this.f24088c).f43332n.obtainMessage(message.what, Pair.create(c10120a.f43317c, th)).sendToTarget();
                        }
                    } finally {
                    }
                }
                return;
            default:
                if (this.f24087b) {
                    int i10 = message.what;
                    C11057a0 c11057a0 = (C11057a0) this.f24088c;
                    switch (i10) {
                        case 1:
                            Bundle data = message.getData();
                            C11272S.m18495F(data);
                            c11057a0.m18182h((String) message.obj, data);
                            return;
                        case 2:
                            c11057a0.m18179e((C11281a0) message.obj);
                            return;
                        case 3:
                            c11057a0.m18178d((C11263I) message.obj);
                            return;
                        case 4:
                            c11057a0.m18175a((C11258D) message.obj);
                            return;
                        case 5:
                            c11057a0.m18180f((List) message.obj);
                            return;
                        case 6:
                            c11057a0.m18181g((CharSequence) message.obj);
                            return;
                        case 7:
                            Bundle bundle = (Bundle) message.obj;
                            C11272S.m18495F(bundle);
                            c11057a0.m18177c(bundle);
                            return;
                        case 8:
                            c11057a0.f47005e.f47031b.m18387X0();
                            return;
                        case 9:
                            int intValue = ((Integer) message.obj).intValue();
                            C11060b0 c11060b0 = c11057a0.f47005e;
                            C0753N c0753n = c11060b0.f47043n;
                            int i11 = c0753n.f2630c;
                            c11060b0.f47043n = new C0753N((C11258D) c0753n.f2631d, (C11281a0) c0753n.f2632e, (C11263I) c0753n.f2633f, c0753n.f2628a, (CharSequence) c0753n.f2634g, intValue, i11, (Bundle) c0753n.f2635h);
                            c11057a0.m18185k();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            c11057a0.m18176b(((Boolean) message.obj).booleanValue());
                            return;
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            int intValue2 = ((Integer) message.obj).intValue();
                            C11060b0 c11060b02 = c11057a0.f47005e;
                            C0753N c0753n2 = c11060b02.f47043n;
                            int i12 = c0753n2.f2629b;
                            c11060b02.f47043n = new C0753N((C11258D) c0753n2.f2631d, (C11281a0) c0753n2.f2632e, (C11263I) c0753n2.f2633f, c0753n2.f2628a, (CharSequence) c0753n2.f2634g, i12, intValue2, (Bundle) c0753n2.f2635h);
                            c11057a0.m18185k();
                            return;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                            C11060b0 c11060b03 = c11057a0.f47005e;
                            if (!c11060b03.f47041l) {
                                c11060b03.m18200b1();
                                return;
                            }
                            C0753N c0753n3 = c11060b03.f47043n;
                            C11281a0 m18194W0 = C11060b0.m18194W0(c11060b03.f47038i.m13060l());
                            InterfaceC11289h m18492a3 = ((C11256B) c11060b03.f47038i.f31039m).f47883e.m18492a();
                            if (m18492a3 != null) {
                                try {
                                    mo18483d = m18492a3.mo18483d();
                                } catch (RemoteException | SecurityException e9) {
                                    Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", e9);
                                }
                                m18492a = ((C11256B) c11060b03.f47038i.f31039m).f47883e.m18492a();
                                if (m18492a != null) {
                                    try {
                                        mo18484n = m18492a.mo18484n();
                                    } catch (RemoteException | SecurityException e10) {
                                        Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", e10);
                                    }
                                    CharSequence charSequence = (CharSequence) c0753n3.f2634g;
                                    c11060b03.f47043n = new C0753N((C11258D) c0753n3.f2631d, m18194W0, (C11263I) c0753n3.f2633f, c0753n3.f2628a, charSequence, mo18483d, mo18484n, (Bundle) c0753n3.f2635h);
                                    m18492a2 = ((C11256B) c11060b03.f47038i.f31039m).f47883e.m18492a();
                                    if (m18492a2 != null) {
                                        try {
                                            mo18485o = m18492a2.mo18485o();
                                        } catch (RemoteException | SecurityException e11) {
                                            Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", e11);
                                        }
                                        c11057a0.m18176b(mo18485o);
                                        c11057a0.f47004d.removeMessages(1);
                                        c11060b03.m18197Y0(false, c11060b03.f47043n);
                                        return;
                                    }
                                    mo18485o = false;
                                    c11057a0.m18176b(mo18485o);
                                    c11057a0.f47004d.removeMessages(1);
                                    c11060b03.m18197Y0(false, c11060b03.f47043n);
                                    return;
                                }
                                mo18484n = -1;
                                CharSequence charSequence2 = (CharSequence) c0753n3.f2634g;
                                c11060b03.f47043n = new C0753N((C11258D) c0753n3.f2631d, m18194W0, (C11263I) c0753n3.f2633f, c0753n3.f2628a, charSequence2, mo18483d, mo18484n, (Bundle) c0753n3.f2635h);
                                m18492a2 = ((C11256B) c11060b03.f47038i.f31039m).f47883e.m18492a();
                                if (m18492a2 != null) {
                                }
                                mo18485o = false;
                                c11057a0.m18176b(mo18485o);
                                c11057a0.f47004d.removeMessages(1);
                                c11060b03.m18197Y0(false, c11060b03.f47043n);
                                return;
                            }
                            mo18483d = -1;
                            m18492a = ((C11256B) c11060b03.f47038i.f31039m).f47883e.m18492a();
                            if (m18492a != null) {
                            }
                            mo18484n = -1;
                            CharSequence charSequence22 = (CharSequence) c0753n3.f2634g;
                            c11060b03.f47043n = new C0753N((C11258D) c0753n3.f2631d, m18194W0, (C11263I) c0753n3.f2633f, c0753n3.f2628a, charSequence22, mo18483d, mo18484n, (Bundle) c0753n3.f2635h);
                            m18492a2 = ((C11256B) c11060b03.f47038i.f31039m).f47883e.m18492a();
                            if (m18492a2 != null) {
                            }
                            mo18485o = false;
                            c11057a0.m18176b(mo18485o);
                            c11057a0.f47004d.removeMessages(1);
                            c11060b03.m18197Y0(false, c11060b03.f47043n);
                            return;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC6042f(C10121b c10121b, Looper looper) {
        super(looper);
        this.f24086a = 1;
        this.f24088c = c10121b;
    }
}
