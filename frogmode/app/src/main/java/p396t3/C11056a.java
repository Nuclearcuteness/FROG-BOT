package p396t3;

import android.net.Uri;
import android.os.Bundle;
import com.frogmode.skeleton.R;
import p129P.AbstractC3489c;
import p304j$.util.Objects;
import p330l6.C10059a;

/* renamed from: t3.a */
/* loaded from: classes3.dex */
public final class C11056a {

    /* renamed from: a */
    public final int f46992a;

    /* renamed from: b */
    public C11112s1 f46993b;

    /* renamed from: c */
    public int f46994c;

    /* renamed from: d */
    public final int f46995d;

    /* renamed from: e */
    public Uri f46996e;

    /* renamed from: f */
    public CharSequence f46997f;

    /* renamed from: g */
    public Bundle f46998g;

    /* renamed from: h */
    public boolean f46999h;

    /* renamed from: i */
    public C10059a f47000i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11056a(int i8) {
        this(i8, r0);
        int i9;
        String str = C11059b.f47012j;
        switch (i8) {
            case 57369:
                i9 = R.drawable.media3_icon_album;
                break;
            case 57370:
                i9 = R.drawable.media3_icon_artist;
                break;
            case 57372:
                i9 = R.drawable.media3_icon_closed_captions;
                break;
            case 57375:
                i9 = R.drawable.media3_icon_fast_forward;
                break;
            case 57376:
                i9 = R.drawable.media3_icon_rewind;
                break;
            case 57396:
                i9 = R.drawable.media3_icon_pause;
                break;
            case 57399:
                i9 = R.drawable.media3_icon_play;
                break;
            case 57403:
                i9 = R.drawable.media3_icon_playlist_add;
                break;
            case 57408:
                i9 = R.drawable.media3_icon_repeat_all;
                break;
            case 57409:
                i9 = R.drawable.media3_icon_repeat_one;
                break;
            case 57410:
                i9 = R.drawable.media3_icon_skip_back;
                break;
            case 57411:
                i9 = R.drawable.media3_icon_shuffle_on;
                break;
            case 57412:
                i9 = R.drawable.media3_icon_next;
                break;
            case 57413:
                i9 = R.drawable.media3_icon_previous;
                break;
            case 57415:
                i9 = R.drawable.media3_icon_stop;
                break;
            case 57416:
                i9 = R.drawable.media3_icon_subtitles;
                break;
            case 57421:
                i9 = R.drawable.media3_icon_volume_down;
                break;
            case 57423:
                i9 = R.drawable.media3_icon_volume_off;
                break;
            case 57424:
                i9 = R.drawable.media3_icon_volume_up;
                break;
            case 57430:
                i9 = R.drawable.media3_icon_skip_forward_10;
                break;
            case 57431:
                i9 = R.drawable.media3_icon_skip_forward_30;
                break;
            case 57432:
                i9 = R.drawable.media3_icon_skip_forward_5;
                break;
            case 57433:
                i9 = R.drawable.media3_icon_skip_back_10;
                break;
            case 57434:
                i9 = R.drawable.media3_icon_skip_back_30;
                break;
            case 57435:
                i9 = R.drawable.media3_icon_skip_back_5;
                break;
            case 57436:
                i9 = R.drawable.media3_icon_queue_add;
                break;
            case 57446:
                i9 = R.drawable.media3_icon_queue_next;
                break;
            case 57447:
                i9 = R.drawable.media3_icon_queue_remove;
                break;
            case 57448:
                i9 = R.drawable.media3_icon_playback_speed;
                break;
            case 57573:
                i9 = R.drawable.media3_icon_feed;
                break;
            case 57669:
                i9 = R.drawable.media3_icon_plus;
                break;
            case 57671:
                i9 = R.drawable.media3_icon_plus_circle_unfilled;
                break;
            case 57675:
                i9 = R.drawable.media3_icon_block;
                break;
            case 57683:
                i9 = R.drawable.media3_icon_flag_unfilled;
                break;
            case 57691:
                i9 = R.drawable.media3_icon_minus;
                break;
            case 58409:
                i9 = R.drawable.media3_icon_quality;
                break;
            case 58654:
                i9 = R.drawable.media3_icon_radio;
                break;
            case 58919:
                i9 = R.drawable.media3_icon_sync;
                break;
            case 59405:
                i9 = R.drawable.media3_icon_share;
                break;
            case 59448:
                i9 = R.drawable.media3_icon_star_unfilled;
                break;
            case 59494:
                i9 = R.drawable.media3_icon_bookmark_unfilled;
                break;
            case 59500:
                i9 = R.drawable.media3_icon_check_circle_unfilled;
                break;
            case 59517:
                i9 = R.drawable.media3_icon_heart_unfilled;
                break;
            case 59576:
                i9 = R.drawable.media3_icon_settings;
                break;
            case 59611:
                i9 = R.drawable.media3_icon_thumb_down_unfilled;
                break;
            case 59612:
                i9 = R.drawable.media3_icon_thumb_up_unfilled;
                break;
            case 60288:
                i9 = R.drawable.media3_icon_playlist_remove;
                break;
            case 61298:
                i9 = R.drawable.media3_icon_subtitles_off;
                break;
            case 61389:
                i9 = R.drawable.media3_icon_playback_speed_1_0;
                break;
            case 61512:
                i9 = R.drawable.media3_icon_signal;
                break;
            case 61916:
                i9 = R.drawable.media3_icon_closed_captions_off;
                break;
            case 62688:
                i9 = R.drawable.media3_icon_playback_speed_1_5;
                break;
            case 62689:
                i9 = R.drawable.media3_icon_playback_speed_1_2;
                break;
            case 62690:
                i9 = R.drawable.media3_icon_playback_speed_0_5;
                break;
            case 62699:
                i9 = R.drawable.media3_icon_playback_speed_2_0;
                break;
            case 63220:
                i9 = R.drawable.media3_icon_skip_forward;
                break;
            case 1040448:
                i9 = R.drawable.media3_icon_repeat_off;
                break;
            case 1040451:
                i9 = R.drawable.media3_icon_shuffle_star;
                break;
            case 1040452:
                i9 = R.drawable.media3_icon_shuffle_off;
                break;
            case 1040470:
                i9 = R.drawable.media3_icon_skip_forward_15;
                break;
            case 1040473:
                i9 = R.drawable.media3_icon_skip_back_15;
                break;
            case 1040711:
                i9 = R.drawable.media3_icon_plus_circle_filled;
                break;
            case 1040712:
                i9 = R.drawable.media3_icon_minus_circle_filled;
                break;
            case 1040713:
                i9 = R.drawable.media3_icon_minus_circle_unfilled;
                break;
            case 1040723:
                i9 = R.drawable.media3_icon_flag_filled;
                break;
            case 1042488:
                i9 = R.drawable.media3_icon_star_filled;
                break;
            case 1042534:
                i9 = R.drawable.media3_icon_bookmark_filled;
                break;
            case 1042540:
                i9 = R.drawable.media3_icon_check_circle_filled;
                break;
            case 1042557:
                i9 = R.drawable.media3_icon_heart_filled;
                break;
            case 1042651:
                i9 = R.drawable.media3_icon_thumb_down_filled;
                break;
            case 1042652:
                i9 = R.drawable.media3_icon_thumb_up_filled;
                break;
            case 1045728:
                i9 = R.drawable.media3_icon_playback_speed_1_8;
                break;
            case 1045730:
                i9 = R.drawable.media3_icon_playback_speed_0_8;
                break;
            default:
                i9 = 0;
                break;
        }
    }

    /* renamed from: a */
    public final C11059b m18171a() {
        int i8;
        int i9 = 1;
        AbstractC3489c.m6425E("Exactly one of sessionCommand and playerCommand should be set", (this.f46993b == null) != (this.f46994c == -1));
        if (this.f47000i == null) {
            int i10 = this.f46994c;
            String str = C11059b.f47012j;
            if (i10 != 1 && (i8 = this.f46992a) != 57399 && i8 != 57396) {
                if (i10 != 11 && i10 != 7) {
                    i9 = 6;
                    if (i10 != 6 && i8 != 57413 && i8 != 57376 && i8 != 57410 && i8 != 57435 && i8 != 57433 && i8 != 1040473 && i8 != 57434) {
                        if (i10 == 12 || i10 == 9 || i10 == 8 || i8 == 57412 || i8 == 57375 || i8 == 63220 || i8 == 57432 || i8 == 57430 || i8 == 1040470 || i8 == 57431) {
                            i9 = 3;
                        }
                    }
                }
                i9 = 2;
            }
            this.f47000i = C10059a.m16018b(i9);
        }
        return new C11059b(this.f46993b, this.f46994c, this.f46992a, this.f46995d, this.f46996e, this.f46997f, this.f46998g, this.f46999h, this.f47000i);
    }

    /* renamed from: b */
    public final void m18172b(String str) {
        this.f46997f = str;
    }

    /* renamed from: c */
    public final void m18173c(Uri uri) {
        AbstractC3489c.m6488y("Only content or resource Uris are supported for CommandButton", Objects.equals(uri.getScheme(), "content") || Objects.equals(uri.getScheme(), "android.resource"));
        this.f46996e = uri;
    }

    /* renamed from: d */
    public final void m18174d(int i8) {
        AbstractC3489c.m6488y("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", this.f46993b == null);
        this.f46994c = i8;
    }

    public C11056a(int i8, int i9) {
        this.f46992a = i8;
        this.f46995d = i9;
        this.f46997f = "";
        this.f46998g = Bundle.EMPTY;
        this.f46994c = -1;
        this.f46999h = true;
    }
}
