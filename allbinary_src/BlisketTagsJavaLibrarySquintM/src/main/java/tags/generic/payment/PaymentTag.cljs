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
;; package tags.generic.payment

(ns PaymentTag (:require-macros [JR]))

(JR/register 'PaymentTag 'StoreValidationTransformTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    (StoreValidationTransformTag/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PaymentTag)] (jinit_0 o) o))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_setName_1 "Basic Payment View")
            (JR/invoke this :jm_setObjectFile_1 "views.generic.payment.ValidationView")
            (if (some? (JR/invoke this :jm_getCommand_0))
                (do
                (if (or (or (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'PaymentData "VIEW")) 0) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'PaymentData "CHANGE")) 0)) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'PaymentData "ADDNEW")) 0))
                    (do
                    nil)
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :INSERT)) 0)
                    (do
                    nil)
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :DELETE)) 0)
                    (do
                    (JR/jreturn (JR/fget this :EVAL_BODY_INCLUDE)))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'PaymentData "SELECT")) 0)
                    (do
                    (JR/jreturn (JR/fget this :EVAL_BODY_INCLUDE)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Such View Command: ") (JR/s (JR/invoke this :jm_getCommand_0))))))))))
                (JR/jreturn (JR/invoke-super 'StoreValidationTransformTag this :jm_doStartTag_0))))
            (JR/jthrow (JR/jvm-new java.lang.Exception "Command Null")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'PaymentTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'PaymentTag "SKIP_BODY"))) :else (throw jt))))))))



