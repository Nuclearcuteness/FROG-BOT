package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.Rating;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.C6062z;
import p188W.AbstractC5147m;
import p384s.C10825e;
import p403u3.C11263I;
import p403u3.C11283b0;

/* renamed from: android.support.v4.media.c */
/* loaded from: classes3.dex */
public final class C6030c {

    /* renamed from: a */
    public final /* synthetic */ int f24043a;

    /* renamed from: b */
    public final Bundle f24044b;

    public C6030c(int i8) {
        this.f24043a = i8;
        switch (i8) {
            case 2:
                this.f24044b = new Bundle();
                break;
            default:
                this.f24044b = new Bundle();
                break;
        }
    }

    /* renamed from: a */
    public void m9909a(String str, Bitmap bitmap) {
        Integer num = (Integer) C11263I.f47898o.get(str);
        if (num != null && num.intValue() != 2) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("The ", str, " key cannot be used to put a Bitmap"));
        }
        this.f24044b.putParcelable(str, bitmap);
    }

    /* renamed from: b */
    public void m9910b(long j8, String str) {
        Integer num = (Integer) C11263I.f47898o.get(str);
        if (num != null && num.intValue() != 0) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("The ", str, " key cannot be used to put a long"));
        }
        this.f24044b.putLong(str, j8);
    }

    /* renamed from: c */
    public void m9911c(String str, C11283b0 c11283b0) {
        Parcelable parcelable;
        Integer num = (Integer) C11263I.f47898o.get(str);
        if (num != null && num.intValue() != 3) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("The ", str, " key cannot be used to put a Rating"));
        }
        if (c11283b0.f47965o == null) {
            boolean m18530c = c11283b0.m18530c();
            int i8 = c11283b0.f47963m;
            if (m18530c) {
                float f8 = c11283b0.f47964n;
                switch (i8) {
                    case 1:
                        c11283b0.f47965o = Rating.newHeartRating(i8 == 1 && f8 == 1.0f);
                        break;
                    case 2:
                        c11283b0.f47965o = Rating.newThumbRating(i8 == 2 && f8 == 1.0f);
                        break;
                    case 3:
                    case 4:
                    case 5:
                        c11283b0.f47965o = Rating.newStarRating(i8, c11283b0.m18529b());
                        break;
                    case 6:
                        if (i8 != 6 || !c11283b0.m18530c()) {
                            f8 = -1.0f;
                        }
                        c11283b0.f47965o = Rating.newPercentageRating(f8);
                        break;
                    default:
                        parcelable = null;
                        break;
                }
                this.f24044b.putParcelable(str, parcelable);
            }
            c11283b0.f47965o = Rating.newUnratedRating(i8);
        }
        parcelable = c11283b0.f47965o;
        this.f24044b.putParcelable(str, parcelable);
    }

    /* renamed from: d */
    public void m9912d(String str, String str2) {
        switch (this.f24043a) {
            case 0:
                C10825e c10825e = MediaMetadataCompat.f24034p;
                if (c10825e.containsKey(str) && ((Integer) c10825e.get(str)).intValue() != 1) {
                    throw new IllegalArgumentException(AbstractC5147m.m8443n("The ", str, " key cannot be used to put a String"));
                }
                this.f24044b.putCharSequence(str, str2);
                return;
            default:
                Integer num = (Integer) C11263I.f47898o.get(str);
                if (num != null && num.intValue() != 1) {
                    throw new IllegalArgumentException(AbstractC5147m.m8443n("The ", str, " key cannot be used to put a String"));
                }
                this.f24044b.putCharSequence(str, str2);
                return;
        }
    }

    /* renamed from: e */
    public void m9913e(CharSequence charSequence, String str) {
        Integer num = (Integer) C11263I.f47898o.get(str);
        if (num != null && num.intValue() != 1) {
            throw new IllegalArgumentException(AbstractC5147m.m8443n("The ", str, " key cannot be used to put a CharSequence"));
        }
        this.f24044b.putCharSequence(str, charSequence);
    }

    public C6030c(MediaMetadataCompat mediaMetadataCompat) {
        this.f24043a = 0;
        Bundle bundle = new Bundle(mediaMetadataCompat.f24038m);
        this.f24044b = bundle;
        C6062z.m10065C(bundle);
    }

    public C6030c(Bundle bundle) {
        this.f24043a = 1;
        this.f24044b = bundle;
    }
}
