
CREATE EXTENSION pg_cron;


SELECT cron.schedule(
               'delete_sent_emails',
               '0 0 * * *',  -- Каждый день в 00:00 UTC
               $$DELETE FROM email_notifications
      WHERE status = 'SENT' AND
            sent_at < CURRENT_DATE$$
       );