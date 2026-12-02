package android.support.v4.media.session;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.v4.media.AbstractC6031d;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import p138Q1.C3646a;
import p140Q3.AbstractC3656a;
import p140Q3.InterfaceC3659d;
import p248c5.AbstractC6537b;
import p403u3.C11262H;
import p403u3.C11266L;
import p403u3.C11269O;
import p403u3.C11271Q;
import p403u3.C11272S;
import p403u3.C11274U;
import p403u3.C11283b0;
import p403u3.InterfaceC11289h;

/* renamed from: android.support.v4.media.session.r */
/* loaded from: classes3.dex */
public final class C6054r extends MediaSession.Callback {

    /* renamed from: a */
    public final /* synthetic */ int f24098a;

    /* renamed from: b */
    public final /* synthetic */ Object f24099b;

    public /* synthetic */ C6054r(int i8, Object obj) {
        this.f24098a = i8;
        this.f24099b = obj;
    }

    /* renamed from: c */
    private final void m10015c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        InterfaceC3659d interfaceC3659d;
        C6057u m10018a = m10018a();
        if (m10018a == null) {
            return;
        }
        C6062z.m10065C(bundle);
        m10016d(m10018a);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                Bundle bundle2 = new Bundle();
                MediaSessionCompat$Token mediaSessionCompat$Token = m10018a.f24110c;
                InterfaceC6040d m9952a = mediaSessionCompat$Token.m9952a();
                bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", m9952a == null ? null : m9952a.asBinder());
                synchronized (mediaSessionCompat$Token.f24056m) {
                    interfaceC3659d = mediaSessionCompat$Token.f24059p;
                }
                AbstractC3656a.m6784I(bundle2, interfaceC3659d);
                resultReceiver.send(0, bundle2);
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                AbstractC6055s abstractC6055s = (AbstractC6055s) this.f24099b;
                abstractC6055s.getClass();
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                AbstractC6055s abstractC6055s2 = (AbstractC6055s) this.f24099b;
                bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                abstractC6055s2.getClass();
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                AbstractC6055s abstractC6055s3 = (AbstractC6055s) this.f24099b;
                abstractC6055s3.getClass();
            } else if (!str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ((AbstractC6055s) this.f24099b).getClass();
            }
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        m10018a.mo10061f(null);
    }

    /* renamed from: d */
    public static void m10016d(C6057u c6057u) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            return;
        }
        MediaSession mediaSession = c6057u.f24108a;
        String str = null;
        if (i8 >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e3) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e3);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        c6057u.mo10061f(new C3646a(-1, -1, str));
    }

    /* renamed from: e */
    public static void m10017e(C11266L c11266l) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            return;
        }
        MediaSession mediaSession = c11266l.f47904a;
        String str = null;
        if (i8 >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e3) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e3);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        c11266l.mo18490d(new C11274U(-1, -1, str));
    }

    /* renamed from: a */
    public C6057u m10018a() {
        C6057u c6057u;
        synchronized (((AbstractC6055s) this.f24099b).f24101b) {
            c6057u = (C6057u) ((AbstractC6055s) this.f24099b).f24103d.get();
        }
        if (c6057u == null || ((AbstractC6055s) this.f24099b) != c6057u.m10057b()) {
            return null;
        }
        return c6057u;
    }

    /* renamed from: b */
    public C11266L m10019b() {
        C11266L c11266l;
        synchronized (((AbstractC6055s) this.f24099b).f24101b) {
            c11266l = (C11266L) ((AbstractC6055s) this.f24099b).f24103d.get();
        }
        if (c11266l == null || ((AbstractC6055s) this.f24099b) != c11266l.m18488b()) {
            return null;
        }
        return c11266l;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        InterfaceC3659d interfaceC3659d;
        switch (this.f24098a) {
            case 0:
                m10015c(str, bundle, resultReceiver);
                return;
            default:
                C11266L m10019b = m10019b();
                if (m10019b == null) {
                    return;
                }
                C11272S.m18495F(bundle);
                m10017e(m10019b);
                try {
                    if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                        if (resultReceiver != null) {
                            Bundle bundle2 = new Bundle();
                            C11271Q c11271q = m10019b.f47906c;
                            InterfaceC11289h m18492a = c11271q.m18492a();
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", m18492a == null ? null : m18492a.asBinder());
                            synchronized (c11271q.f47921m) {
                                interfaceC3659d = c11271q.f47924p;
                            }
                            AbstractC3656a.m6784I(bundle2, interfaceC3659d);
                            resultReceiver.send(0, bundle2);
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                        if (bundle != null) {
                            ((AbstractC6055s) this.f24099b).mo10042c((C11262H) AbstractC6537b.m11516u(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), C11262H.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                        if (bundle != null) {
                            ((AbstractC6055s) this.f24099b).mo10043d((C11262H) AbstractC6537b.m11516u(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), C11262H.CREATOR), bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                        if (bundle != null) {
                            ((AbstractC6055s) this.f24099b).mo10054x((C11262H) AbstractC6537b.m11516u(bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), C11262H.CREATOR));
                        }
                    } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                        ArrayList arrayList = m10019b.f47911h;
                        if (arrayList != null && bundle != null) {
                            int i8 = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                            C11269O c11269o = (i8 < 0 || i8 >= arrayList.size()) ? null : (C11269O) arrayList.get(i8);
                            if (c11269o != null) {
                                ((AbstractC6055s) this.f24099b).mo10054x(c11269o.f47917m);
                            }
                        }
                    } else {
                        ((AbstractC6055s) this.f24099b).mo10044e(str, bundle, resultReceiver);
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                }
                m10019b.mo18490d(null);
                return;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onCustomAction(String str, Bundle bundle) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    C6062z.m10065C(bundle);
                    m10016d(m10018a);
                    try {
                        boolean equals = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                        AbstractC6055s abstractC6055s = (AbstractC6055s) this.f24099b;
                        if (equals) {
                            C6062z.m10065C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                            C6062z.m10065C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                            C6062z.m10065C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            C6062z.m10065C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE");
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE");
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            C6062z.m10065C(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            abstractC6055s.getClass();
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            abstractC6055s.getClass();
                        } else {
                            abstractC6055s.mo3167f(str);
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    C11272S.m18495F(bundle);
                    m10017e(m10019b);
                    try {
                        boolean equals2 = str.equals("android.support.v4.media.session.action.PLAY_FROM_URI");
                        AbstractC6055s abstractC6055s2 = (AbstractC6055s) this.f24099b;
                        if (equals2) {
                            if (bundle != null) {
                                Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                C11272S.m18495F(bundle2);
                                abstractC6055s2.mo10049s(uri, bundle2);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            abstractC6055s2.mo10050t();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (bundle != null) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                C11272S.m18495F(bundle3);
                                abstractC6055s2.mo10051u(string, bundle3);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (bundle != null) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle4 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                C11272S.m18495F(bundle4);
                                abstractC6055s2.mo10052v(string2, bundle4);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (bundle != null) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                Bundle bundle5 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                C11272S.m18495F(bundle5);
                                abstractC6055s2.mo10053w(uri2, bundle5);
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (bundle != null) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                                abstractC6055s2.getClass();
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (bundle != null) {
                                abstractC6055s2.mo10034F(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (bundle != null) {
                                abstractC6055s2.mo10035G(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (bundle != null) {
                                C11283b0 c11283b0 = (C11283b0) AbstractC6537b.m11516u(bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), C11283b0.CREATOR);
                                C11272S.m18495F(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                abstractC6055s2.mo10033E(c11283b0);
                            }
                        } else if (!str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            abstractC6055s2.mo10045g(str, bundle);
                        } else if (bundle != null) {
                            abstractC6055s2.mo10031C(bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                        }
                    } catch (BadParcelableException unused2) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onFastForward() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10046h();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final boolean onMediaButtonEvent(Intent intent) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    boolean mo3168i = ((AbstractC6055s) this.f24099b).mo3168i(intent);
                    m10018a.mo10061f(null);
                    if (mo3168i || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    boolean mo3168i2 = ((AbstractC6055s) this.f24099b).mo3168i(intent);
                    m10019b.mo18490d(null);
                    if (mo3168i2 || super.onMediaButtonEvent(intent)) {
                    }
                }
                break;
        }
        return true;
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPause() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).mo3169k();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo3169k();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlay() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).mo3170n();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo3170n();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    C6062z.m10065C(bundle);
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    C11272S.m18495F(bundle);
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10047q(str, bundle);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromSearch(String str, Bundle bundle) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    C6062z.m10065C(bundle);
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    C11272S.m18495F(bundle);
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10048r(str, bundle);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    C6062z.m10065C(bundle);
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    C11272S.m18495F(bundle);
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10049s(uri, bundle);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepare() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10050t();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    C6062z.m10065C(bundle);
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    C11272S.m18495F(bundle);
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10051u(str, bundle);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    C6062z.m10065C(bundle);
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    C11272S.m18495F(bundle);
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10052v(str, bundle);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    C6062z.m10065C(bundle);
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    C11272S.m18495F(bundle);
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10053w(uri, bundle);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onRewind() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10055y();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSeekTo(long j8) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).mo3171z(j8);
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo3171z(j8);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetPlaybackSpeed(float f8) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10031C(f8);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSetRating(Rating rating) {
        float f8;
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    RatingCompat ratingCompat = null;
                    if (rating != null) {
                        int m9915b = AbstractC6031d.m9915b(rating);
                        if (!AbstractC6031d.m9918e(rating)) {
                            switch (m9915b) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    ratingCompat = new RatingCompat(m9915b, -1.0f);
                                    break;
                            }
                        } else {
                            switch (m9915b) {
                                case 1:
                                    ratingCompat = new RatingCompat(1, AbstractC6031d.m9917d(rating) ? 1.0f : 0.0f);
                                    break;
                                case 2:
                                    ratingCompat = new RatingCompat(2, AbstractC6031d.m9919f(rating) ? 1.0f : 0.0f);
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float m9916c = AbstractC6031d.m9916c(rating);
                                    if (m9915b == 3) {
                                        f8 = 3.0f;
                                    } else if (m9915b == 4) {
                                        f8 = 4.0f;
                                    } else if (m9915b != 5) {
                                        Log.e("Rating", "Invalid rating style (" + m9915b + ") for a star rating");
                                        break;
                                    } else {
                                        f8 = 5.0f;
                                    }
                                    if (m9916c >= 0.0f && m9916c <= f8) {
                                        ratingCompat = new RatingCompat(m9915b, m9916c);
                                        break;
                                    } else {
                                        Log.e("Rating", "Trying to set out of range star-based rating");
                                        break;
                                    }
                                    break;
                                case 6:
                                    float m9914a = AbstractC6031d.m9914a(rating);
                                    if (m9914a >= 0.0f && m9914a <= 100.0f) {
                                        ratingCompat = new RatingCompat(6, m9914a);
                                        break;
                                    } else {
                                        Log.e("Rating", "Invalid percentage-based rating value");
                                        break;
                                    }
                                    break;
                            }
                        }
                        ratingCompat.getClass();
                    }
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10032D(C11283b0.m18526a(rating));
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToNext() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).mo3165H();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo3165H();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToPrevious() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).mo3166K();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo3166K();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onSkipToQueueItem(long j8) {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10036N(j8);
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaSession.Callback
    public final void onStop() {
        switch (this.f24098a) {
            case 0:
                C6057u m10018a = m10018a();
                if (m10018a != null) {
                    m10016d(m10018a);
                    ((AbstractC6055s) this.f24099b).getClass();
                    m10018a.mo10061f(null);
                    break;
                }
                break;
            default:
                C11266L m10019b = m10019b();
                if (m10019b != null) {
                    m10017e(m10019b);
                    ((AbstractC6055s) this.f24099b).mo10037O();
                    m10019b.mo18490d(null);
                    break;
                }
                break;
        }
    }
}
