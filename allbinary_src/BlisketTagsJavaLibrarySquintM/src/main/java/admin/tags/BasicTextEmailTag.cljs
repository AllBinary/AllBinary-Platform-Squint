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
;; package admin.tags

(ns BasicTextEmailTag (:require-macros [JR]))

(JR/register 'BasicTextEmailTag 'CustomTagSupport '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :subject nil)
  (JR/fdefault this :body nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (CustomTagSupport/jinit_0 this) (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicTextEmailTag)] (jinit_0 o) o))

    
(defn jm_setSubject_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :subject @l_value)))
(JR/signature 'BasicTextEmailTag :jm_setSubject_1 "Ljava/lang/String;" 'jm_setSubject_1)

    
(defn jm_setBody_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :body @l_value)))
(JR/signature 'BasicTextEmailTag :jm_setBody_1 "Ljava/lang/String;" 'jm_setBody_1)

    
(defn jm_send_0 [this]
  (let [ l_propertiesHashMap (volatile! nil) l_anyType (volatile! nil) l_method (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_propertiesHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
            (JR/invoke @l_propertiesHashMap :jm_put_2 "Subject" (JR/fget this :subject))
            (JR/invoke @l_propertiesHashMap :jm_put_2 "Body" (JR/fget this :body))
            (vreset! l_anyType (JR/invoke (BasicTextEmailHelperFactory/jnew_0) :jm_getInstance_2 @l_propertiesHashMap (JR/fget this :pageContext)))
            (vreset! l_method (JR/invoke (JR/class-name @l_anyType) :jm_getMethod_2 "send" nil))
            (JR/invoke @l_method :jm_invoke_2 @l_anyType nil)
            (JR/jreturn "Email Sent"))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to Send Email.")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "send()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (JR/invoke this :jm_send_0))
            (JR/jreturn (JR/sget 'BasicTextEmailTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'BasicTextEmailTag "SKIP_BODY"))) :else (throw jt))))))))



