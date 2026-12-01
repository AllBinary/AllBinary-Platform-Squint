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
;; package tags.admin

(ns UserNameOrderHistoryTag (:require-macros [JR]))

(JR/register 'UserNameOrderHistoryTag 'StoreValidationTransformTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :status nil)
  this)

    
(defn jinit_0 [this]
  (let []
        (StoreValidationTransformTag/jinit_0 this) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserNameOrderHistoryTag)] (jinit_0 o) o))

    
(defn jm_setStatus_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :status @l_value)))
(JR/signature 'UserNameOrderHistoryTag :jm_setStatus_1 "Ljava/lang/String;" 'jm_setStatus_1)

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_setName_1 "Range Order History View")
            (JR/invoke this :jm_setObjectFile_1 "views.admin.orderhistory.UserNameOrderHistoryView")
            (if (some? (JR/invoke this :jm_getCommand_0))
                (do
                (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "VIEW")) 0)
                    (do
                    nil)
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Such View Command: ") (JR/s (JR/invoke this :jm_getCommand_0)))))))
                (JR/jreturn (JR/invoke-super 'StoreValidationTransformTag this :jm_doStartTag_0))))
            (JR/jthrow (JR/jvm-new java.lang.Exception "Command Null")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'UserNameOrderHistoryTag "SKIP_BODY"))) :else (throw jt))))))))



