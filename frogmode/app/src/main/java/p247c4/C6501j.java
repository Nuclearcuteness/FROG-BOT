package p247c4;

import androidx.work.impl.WorkDatabase;
import org.chromium.net.UrlRequest;
import p041E6.C0907f;
import p047F3.AbstractC1081t;
import p090K3.C1992i;
import p129P.AbstractC3488b;
import p166T3.C4503d;
import p166T3.C4508i;
import p188W.AbstractC5147m;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: c4.j */
/* loaded from: classes.dex */
public final class C6501j extends AbstractC1081t {

    /* renamed from: d */
    public final /* synthetic */ int f26236d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6501j(WorkDatabase workDatabase, int i8) {
        super(workDatabase);
        this.f26236d = i8;
    }

    @Override // p047F3.AbstractC1081t
    /* renamed from: c */
    public final String mo2172c() {
        switch (this.f26236d) {
            case 0:
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            case 1:
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            case 2:
                return "DELETE from WorkProgress where work_spec_id=?";
            case 3:
                return "DELETE FROM WorkProgress";
            case 4:
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            case 5:
                return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
            case 6:
                return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
            case 7:
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            case 8:
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            case 9:
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            case 10:
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            case 11:
                return "UPDATE workspec SET stop_reason=? WHERE id=?";
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return "DELETE FROM workspec WHERE id=?";
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return "UPDATE workspec SET state=? WHERE id=?";
            case AbstractC12295c.f51960e /* 15 */:
                return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
            case 16:
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
            case 17:
                return "UPDATE workspec SET output=? WHERE id=?";
            case 18:
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            case 19:
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            default:
                return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    /* renamed from: e */
    public void m11350e(C1992i c1992i, Object obj) {
        int i8;
        C6510s c6510s = (C6510s) obj;
        int i9 = 1;
        String str = c6510s.f26274a;
        c1992i.mo2166h(1, str);
        c1992i.mo2162C(2, AbstractC3488b.m6393e0(c6510s.f26275b));
        c1992i.mo2166h(3, c6510s.f26276c);
        c1992i.mo2166h(4, c6510s.f26277d);
        C4508i c4508i = c6510s.f26278e;
        C4508i c4508i2 = C4508i.f17452b;
        c1992i.mo2163I(5, AbstractC3488b.m6395f0(c4508i));
        c1992i.mo2163I(6, AbstractC3488b.m6395f0(c6510s.f26279f));
        c1992i.mo2162C(7, c6510s.f26280g);
        c1992i.mo2162C(8, c6510s.f26281h);
        c1992i.mo2162C(9, c6510s.f26282i);
        c1992i.mo2162C(10, c6510s.f26284k);
        int i10 = c6510s.f26285l;
        AbstractC5147m.m8455z(i10, "backoffPolicy");
        int m18602c = AbstractC11375i.m18602c(i10);
        if (m18602c == 0) {
            i8 = 0;
        } else {
            if (m18602c != 1) {
                throw new C0907f();
            }
            i8 = 1;
        }
        c1992i.mo2162C(11, i8);
        c1992i.mo2162C(12, c6510s.f26286m);
        c1992i.mo2162C(13, c6510s.f26287n);
        c1992i.mo2162C(14, c6510s.f26288o);
        c1992i.mo2162C(15, c6510s.f26289p);
        c1992i.mo2162C(16, c6510s.f26290q ? 1L : 0L);
        int i11 = c6510s.f26291r;
        AbstractC5147m.m8455z(i11, "policy");
        int m18602c2 = AbstractC11375i.m18602c(i11);
        if (m18602c2 == 0) {
            i9 = 0;
        } else if (m18602c2 != 1) {
            throw new C0907f();
        }
        c1992i.mo2162C(17, i9);
        c1992i.mo2162C(18, c6510s.f26292s);
        c1992i.mo2162C(19, c6510s.f26293t);
        c1992i.mo2162C(20, c6510s.f26294u);
        c1992i.mo2162C(21, c6510s.f26295v);
        c1992i.mo2162C(22, c6510s.f26296w);
        String str2 = c6510s.f26297x;
        if (str2 == null) {
            c1992i.mo2169n(23);
        } else {
            c1992i.mo2166h(23, str2);
        }
        C4503d c4503d = c6510s.f26283j;
        c1992i.mo2162C(24, AbstractC3488b.m6379T(c4503d.f17436a));
        c1992i.mo2163I(25, AbstractC3488b.m6363D(c4503d.f17437b));
        c1992i.mo2162C(26, c4503d.f17438c ? 1L : 0L);
        c1992i.mo2162C(27, c4503d.f17439d ? 1L : 0L);
        c1992i.mo2162C(28, c4503d.f17440e ? 1L : 0L);
        c1992i.mo2162C(29, c4503d.f17441f ? 1L : 0L);
        c1992i.mo2162C(30, c4503d.f17442g);
        c1992i.mo2162C(31, c4503d.f17443h);
        c1992i.mo2163I(32, AbstractC3488b.m6391d0(c4503d.f17444i));
        c1992i.mo2166h(33, str);
    }
}
