;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.communication.smtp.queue

(ns BasicEmailQueue (:require-macros [JR]))

(JR/register 'BasicEmailQueue 'BasicQueue '[EmailQueueInterface])

(def jsv_instance (atom nil))
(def jsv_basicEmailQueue (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))
(defn jstatic_basicEmailQueue [] (JR/ensure-init jclinit-state jclinit) @jsv_basicEmailQueue)
(defn jstatic_set_basicEmailQueue [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_basicEmailQueue v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BasicEmailQueue/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (BasicQueue/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicEmailQueue)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (JR/locking (JR/the-ns 'BasicEmailQueue) (let [this nil]
        (if (nil? (BasicEmailQueue/jstatic_basicEmailQueue))
            (do
            (BasicEmailQueue/jstatic_set_basicEmailQueue (BasicEmailQueue/jnew_0))))
        (BasicEmailQueue/jstatic_basicEmailQueue))))

    
(defn jm_offer_1 [this p_emailInterface]
  (JR/locking this (let [ l_emailInterface (volatile! p_emailInterface)]
        (JR/invoke this :jm_offer_1 @l_emailInterface)
        (JR/invoke this :jm_post_1 @l_emailInterface)
        true)))
(JR/signature 'BasicEmailQueue :jm_offer_1 "Lorg/allbinary/logic/communication/smtp/EmailInterface;" 'jm_offer_1)

    
(defn jm_remove_1 [this p_emailInterface]
  (JR/locking this (let [ l_emailInterface (volatile! p_emailInterface)]
        (JR/invoke this :jm_remove_1 @l_emailInterface))))
(JR/signature 'BasicEmailQueue :jm_remove_1 "Lorg/allbinary/logic/communication/smtp/EmailInterface;" 'jm_remove_1)

    
(defn jm_remove_0 [this]
  (JR/locking this (let []
        nil)))

    
(defn jm_post_1 [this p_emailInterface]
  (JR/locking this (let [ l_emailInterface (volatile! p_emailInterface)]
        (if (JR/invoke this :jm_send_1 @l_emailInterface)
            (do
            (JR/invoke this :jm_remove_1 @l_emailInterface)
            (JR/invoke this :jm_processAllUnsent_0))))))
(JR/signature 'BasicEmailQueue :jm_post_1 "Lorg/allbinary/logic/communication/smtp/EmailInterface;" 'jm_post_1)

    
(defn jm_processAllUnsent_0 [this]
  (JR/locking this (let [ l_size (volatile! nil) l_emailInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke (JR/fget this :queueVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_emailInterface (JR/invoke (JR/fget this :queueVector) :jm_get_1 @l_index))
            (if (JR/invoke this :jm_send_1 @l_emailInterface)
                (do
                (JR/invoke this :jm_remove_1 @l_emailInterface)
                (JR/invoke this :jm_processAllUnsent_0))))))))

    
(defn jm_send_1 [this p_emailInterface]
  (JR/locking this (let [ l_emailInterface (volatile! p_emailInterface) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Sending: ") (JR/s (JR/invoke @l_emailInterface :jm_log_0))) this "send")))
            (javax.mail.Transport/send (JR/invoke @l_emailInterface :jm_getMimeMessage_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Email Send Debug: ") (JR/s (JR/invoke @l_emailInterface :jm_getDebugInfo_0))) this "send")))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Failed Email Send Debug: ") (JR/s (JR/invoke @l_emailInterface :jm_getDebugInfo_0))) this "send" @l_e)))
            (JR/jreturn false)) :else (throw jt)))))))))
(JR/signature 'BasicEmailQueue :jm_send_1 "Lorg/allbinary/logic/communication/smtp/EmailInterface;" 'jm_send_1)



