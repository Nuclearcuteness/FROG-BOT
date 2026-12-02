package com.google.android.gms.cast.framework.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.KeyEvent;
import androidx.annotation.Keep;
import com.google.android.gms.internal.cast.AbstractC6753u;
import p040E5.C0889q;
import p049F5.AbstractC1099g;
import p049F5.C1094b;
import p049F5.C1096d;
import p049F5.C1100h;
import p049F5.C1115w;
import p049F5.InterfaceC1117y;
import p058G5.C1305h;
import p058G5.C1306i;
import p058G5.C1307j;
import p083J5.C1930b;
import p134P5.AbstractC3556s;

@Keep
/* loaded from: classes3.dex */
public class MediaIntentReceiver extends BroadcastReceiver {
    public static final String ACTION_DISCONNECT = "com.google.android.gms.cast.framework.action.DISCONNECT";
    public static final String ACTION_FORWARD = "com.google.android.gms.cast.framework.action.FORWARD";
    public static final String ACTION_REWIND = "com.google.android.gms.cast.framework.action.REWIND";
    public static final String ACTION_SKIP_NEXT = "com.google.android.gms.cast.framework.action.SKIP_NEXT";
    public static final String ACTION_SKIP_PREV = "com.google.android.gms.cast.framework.action.SKIP_PREV";
    public static final String ACTION_STOP_CASTING = "com.google.android.gms.cast.framework.action.STOP_CASTING";
    public static final String ACTION_TOGGLE_PLAYBACK = "com.google.android.gms.cast.framework.action.TOGGLE_PLAYBACK";
    public static final String EXTRA_SKIP_STEP_MS = "googlecast-extra_skip_step_ms";
    private static final String TAG = "MediaIntentReceiver";
    private static final C1930b log = new C1930b(TAG, null);

    private static C1305h getRemoteMediaClient(C1096d c1096d) {
        boolean z8 = false;
        if (c1096d == null) {
            return null;
        }
        AbstractC3556s.m6541b();
        InterfaceC1117y interfaceC1117y = c1096d.f3901a;
        if (interfaceC1117y != null) {
            try {
                C1115w c1115w = (C1115w) interfaceC1117y;
                Parcel m9626D0 = c1115w.m9626D0(c1115w.m9630k0(), 5);
                int i8 = AbstractC6753u.f27176a;
                boolean z9 = m9626D0.readInt() != 0;
                m9626D0.recycle();
                z8 = z9;
            } catch (RemoteException e3) {
                AbstractC1099g.f3900b.m3976a(e3, "Unable to call %s on %s.", "isConnected", InterfaceC1117y.class.getSimpleName());
            }
        }
        if (!z8) {
            return null;
        }
        AbstractC3556s.m6541b();
        return c1096d.f3896j;
    }

    private void seek(C1096d c1096d, long j8) {
        C1305h remoteMediaClient;
        if (j8 == 0 || (remoteMediaClient = getRemoteMediaClient(c1096d)) == null || remoteMediaClient.m2762i() || remoteMediaClient.m2766m()) {
            return;
        }
        C0889q c0889q = new C0889q(remoteMediaClient.m2754a() + j8);
        AbstractC3556s.m6541b();
        if (remoteMediaClient.m2776x()) {
            C1305h.m2753y(new C1307j(remoteMediaClient, c0889q, 2));
        } else {
            C1305h.m2752s();
        }
    }

    private void togglePlayback(C1096d c1096d) {
        C1305h remoteMediaClient = getRemoteMediaClient(c1096d);
        if (remoteMediaClient == null) {
            return;
        }
        remoteMediaClient.m2769p();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        char c6;
        String action = intent.getAction();
        log.m3977b("onReceive action: %s", action);
        if (action == null) {
            return;
        }
        C1094b m2205b = C1094b.m2205b(context);
        m2205b.getClass();
        AbstractC3556s.m6541b();
        C1100h c1100h = m2205b.f3861c;
        AbstractC1099g m2218d = c1100h.m2218d();
        if (m2218d != null) {
            switch (action.hashCode()) {
                case -1699820260:
                    if (action.equals(ACTION_REWIND)) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -945151566:
                    if (action.equals(ACTION_SKIP_NEXT)) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -945080078:
                    if (action.equals(ACTION_SKIP_PREV)) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -668151673:
                    if (action.equals(ACTION_STOP_CASTING)) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -124479363:
                    if (action.equals(ACTION_DISCONNECT)) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 235550565:
                    if (action.equals(ACTION_TOGGLE_PLAYBACK)) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1362116196:
                    if (action.equals(ACTION_FORWARD)) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1997055314:
                    if (action.equals("android.intent.action.MEDIA_BUTTON")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    onReceiveActionTogglePlayback(m2218d);
                    break;
                case 1:
                    onReceiveActionSkipNext(m2218d);
                    break;
                case 2:
                    onReceiveActionSkipPrev(m2218d);
                    break;
                case 3:
                    onReceiveActionForward(m2218d, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                    break;
                case 4:
                    onReceiveActionRewind(m2218d, intent.getLongExtra(EXTRA_SKIP_STEP_MS, 0L));
                    break;
                case 5:
                    c1100h.m2216b(true);
                    break;
                case 6:
                    c1100h.m2216b(false);
                    break;
                case 7:
                    onReceiveActionMediaButton(m2218d, intent);
                    break;
                default:
                    onReceiveOtherAction(context, action, intent);
                    break;
            }
        }
    }

    public void onReceiveActionForward(AbstractC1099g abstractC1099g, long j8) {
        if (abstractC1099g instanceof C1096d) {
            seek((C1096d) abstractC1099g, j8);
        }
    }

    public void onReceiveActionMediaButton(AbstractC1099g abstractC1099g, Intent intent) {
        if ((abstractC1099g instanceof C1096d) && intent.hasExtra("android.intent.extra.KEY_EVENT")) {
            Bundle extras = intent.getExtras();
            AbstractC3556s.m6544e(extras);
            KeyEvent keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT");
            if (keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 85) {
                togglePlayback((C1096d) abstractC1099g);
            }
        }
    }

    public void onReceiveActionRewind(AbstractC1099g abstractC1099g, long j8) {
        if (abstractC1099g instanceof C1096d) {
            seek((C1096d) abstractC1099g, -j8);
        }
    }

    public void onReceiveActionSkipNext(AbstractC1099g abstractC1099g) {
        C1305h remoteMediaClient;
        if (!(abstractC1099g instanceof C1096d) || (remoteMediaClient = getRemoteMediaClient((C1096d) abstractC1099g)) == null || remoteMediaClient.m2766m()) {
            return;
        }
        AbstractC3556s.m6541b();
        if (remoteMediaClient.m2776x()) {
            C1305h.m2753y(new C1306i(remoteMediaClient, 2));
        } else {
            C1305h.m2752s();
        }
    }

    public void onReceiveActionSkipPrev(AbstractC1099g abstractC1099g) {
        C1305h remoteMediaClient;
        if (!(abstractC1099g instanceof C1096d) || (remoteMediaClient = getRemoteMediaClient((C1096d) abstractC1099g)) == null || remoteMediaClient.m2766m()) {
            return;
        }
        AbstractC3556s.m6541b();
        if (remoteMediaClient.m2776x()) {
            C1305h.m2753y(new C1306i(remoteMediaClient, 1));
        } else {
            C1305h.m2752s();
        }
    }

    public void onReceiveActionTogglePlayback(AbstractC1099g abstractC1099g) {
        if (abstractC1099g instanceof C1096d) {
            togglePlayback((C1096d) abstractC1099g);
        }
    }

    public void onReceiveOtherAction(Context context, String str, Intent intent) {
    }

    @Deprecated
    public void onReceiveOtherAction(String str, Intent intent) {
        onReceiveOtherAction(null, str, intent);
    }
}
