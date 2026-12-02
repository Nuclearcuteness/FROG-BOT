package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import androidx.mediarouter.app.C6266p;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p384s.C10825e;
import p396t3.C11057a0;
import p403u3.C11258D;
import p403u3.C11263I;
import p403u3.C11269O;
import p403u3.C11272S;
import p403u3.C11281a0;
import p403u3.C11285d;

/* renamed from: android.support.v4.media.session.e */
/* loaded from: classes3.dex */
public final class C6041e extends MediaController.Callback {

    /* renamed from: a */
    public final /* synthetic */ int f24084a = 0;

    /* renamed from: b */
    public final WeakReference f24085b;

    public C6041e(C11057a0 c11057a0) {
        this.f24085b = new WeakReference(c11057a0);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        switch (this.f24084a) {
            case 0:
                if (((C6266p) this.f24085b.get()) != null) {
                    playbackInfo.getPlaybackType();
                    playbackInfo.getAudioAttributes();
                    if (Build.VERSION.SDK_INT >= 26) {
                    }
                    playbackInfo.getVolumeControl();
                    playbackInfo.getMaxVolume();
                    playbackInfo.getCurrentVolume();
                    break;
                }
                break;
            default:
                C11057a0 c11057a0 = (C11057a0) this.f24085b.get();
                if (c11057a0 != null && playbackInfo != null) {
                    c11057a0.m18175a(new C11258D(playbackInfo.getPlaybackType(), C11285d.m18531a(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onExtrasChanged(Bundle bundle) {
        switch (this.f24084a) {
            case 0:
                C6062z.m10065C(bundle);
                break;
            default:
                C11272S.m18495F(bundle);
                C11057a0 c11057a0 = (C11057a0) this.f24085b.get();
                if (c11057a0 != null) {
                    c11057a0.m18177c(bundle);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        MediaMetadataCompat mediaMetadataCompat = null;
        C11263I c11263i = null;
        WeakReference weakReference = this.f24085b;
        switch (this.f24084a) {
            case 0:
                C6266p c6266p = (C6266p) weakReference.get();
                if (c6266p != null) {
                    C10825e c10825e = MediaMetadataCompat.f24034p;
                    if (mediaMetadata != null) {
                        Parcel obtain = Parcel.obtain();
                        mediaMetadata.writeToParcel(obtain, 0);
                        obtain.setDataPosition(0);
                        MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                        obtain.recycle();
                        createFromParcel.f24039n = mediaMetadata;
                        mediaMetadataCompat = createFromParcel;
                    }
                    c6266p.m10663a(mediaMetadataCompat);
                    break;
                }
                break;
            default:
                C11057a0 c11057a0 = (C11057a0) weakReference.get();
                if (c11057a0 != null) {
                    C10825e c10825e2 = C11263I.f47898o;
                    if (mediaMetadata != null) {
                        Parcel obtain2 = Parcel.obtain();
                        mediaMetadata.writeToParcel(obtain2, 0);
                        obtain2.setDataPosition(0);
                        C11263I createFromParcel2 = C11263I.CREATOR.createFromParcel(obtain2);
                        obtain2.recycle();
                        createFromParcel2.f47901n = mediaMetadata;
                        c11263i = createFromParcel2;
                    }
                    c11057a0.m18178d(c11263i);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        switch (this.f24084a) {
            case 0:
                C6266p c6266p = (C6266p) this.f24085b.get();
                if (c6266p != null && c6266p.f25167c == null) {
                    c6266p.m10664b(PlaybackStateCompat.m9955a(playbackState));
                    break;
                }
                break;
            default:
                C11057a0 c11057a0 = (C11057a0) this.f24085b.get();
                if (c11057a0 != null && c11057a0.f47003c == null) {
                    c11057a0.m18179e(C11281a0.m18525a(playbackState));
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueChanged(List list) {
        MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem;
        switch (this.f24084a) {
            case 0:
                if (((C6266p) this.f24085b.get()) != null && list != null) {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (Object obj : list) {
                        if (obj != null) {
                            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
                            mediaSessionCompat$QueueItem = new MediaSessionCompat$QueueItem(MediaDescriptionCompat.m9889a(AbstractC6060x.m10063b(queueItem)), AbstractC6060x.m10064c(queueItem));
                        } else {
                            mediaSessionCompat$QueueItem = null;
                        }
                        arrayList.add(mediaSessionCompat$QueueItem);
                    }
                    break;
                }
                break;
            default:
                C11057a0 c11057a0 = (C11057a0) this.f24085b.get();
                if (c11057a0 != null) {
                    c11057a0.m18180f(C11269O.m18491a(list));
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueTitleChanged(CharSequence charSequence) {
        switch (this.f24084a) {
            case 0:
                break;
            default:
                C11057a0 c11057a0 = (C11057a0) this.f24085b.get();
                if (c11057a0 != null) {
                    c11057a0.m18181g(charSequence);
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        switch (this.f24084a) {
            case 0:
                C6266p c6266p = (C6266p) this.f24085b.get();
                if (c6266p != null) {
                    c6266p.m10666d();
                    break;
                }
                break;
            default:
                C11057a0 c11057a0 = (C11057a0) this.f24085b.get();
                if (c11057a0 != null) {
                    c11057a0.f47005e.f47031b.m18387X0();
                    break;
                }
                break;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionEvent(String str, Bundle bundle) {
        switch (this.f24084a) {
            case 0:
                C6062z.m10065C(bundle);
                break;
            default:
                C11272S.m18495F(bundle);
                C11057a0 c11057a0 = (C11057a0) this.f24085b.get();
                if (c11057a0 != null) {
                    if (c11057a0.f47003c == null || Build.VERSION.SDK_INT >= 23) {
                        c11057a0.m18182h(str, bundle);
                        break;
                    }
                }
                break;
        }
    }

    public C6041e(C6266p c6266p) {
        this.f24085b = new WeakReference(c6266p);
    }
}
