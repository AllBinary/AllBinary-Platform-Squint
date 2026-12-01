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
;; package tags

(ns ValidationTransformTag (:require-macros [JR]))

(JR/register 'ValidationTransformTag 'TransformTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :xslFile nil)
  (JR/fdefault this :logic false)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
        (TransformTag/jinit_1 this (ValidatedViewHelperFactory/jnew_0)) (jinitfields this)
        (JR/fset this :logic true))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ValidationTransformTag)] (jinit_0 o) o))

    
(defn jm_setXsl_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :xslFile @l_value)
        (JR/invoke this :jm_setTemplateFile_1 (JR/fget this :xslFile))))
(JR/signature 'ValidationTransformTag :jm_setXsl_1 "Ljava/lang/String;" 'jm_setXsl_1)

    
(defn jm_setLogic_1 [this p_logic]
  (let [ l_logic (volatile! p_logic)]
        (JR/fset this :logic @l_logic)))
(JR/signature 'ValidationTransformTag :jm_setLogic_1 "Z" 'jm_setLogic_1)

    
(defn jm_isValid_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/invoke this :jm_getHelper_0)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 (JR/fget (JR/fget this :commonStrings) :IS_VALID) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/invoke this :jm_getHelper_0) nil))
            (JR/jreturn (JR/invoke @l_result :jm_booleanValue_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_addressHelperClass (JR/class-name (JR/invoke this :jm_getHelper_0)))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "validationInfo" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/invoke this :jm_getHelper_0) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "validationInfo()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_request (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (vreset! l_request (JR/invoke (JR/fget this :pageContext) :jm_getRequest_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "ValidationViewTag Start For: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getName_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "\nView FIle: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getObjectFile_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "\nRequest URI: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_request :jm_getRequestURI_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
            (JR/invoke this :jm_setHelper_0)
            (if (JR/invoke this :jm_isValid_0)
                (do
                (JR/invoke-super 'TransformTag this :jm_doStartTag_0)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "View File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getObjectFile_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "\nLogic includes body if true=")
                    (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/fget this :logic))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                (if (JR/fget this :logic)
                    (do
                    (JR/jreturn (JR/sget 'ValidationTransformTag "EVAL_BODY_INCLUDE")))
                    (do
                    (JR/jreturn (JR/sget 'ValidationTransformTag "SKIP_BODY")))))
                (do
                (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (JR/invoke this :jm_validationInfo_0))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "View File: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getObjectFile_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "\nisValid()=false")
                    (JR/invoke @l_stringBuffer :jm_append_1 "\nLogic skips body if true=")
                    (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/fget this :logic))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
                (if (JR/fget this :logic)
                    (do
                    (JR/jreturn (JR/sget 'ValidationTransformTag "SKIP_BODY")))
                    (do
                    (JR/jreturn (JR/sget 'ValidationTransformTag "EVAL_BODY_INCLUDE")))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'ValidationTransformTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'ValidationTransformTag "SKIP_BODY"))) :else (throw jt))))))))

    
(defn jm_doEndTag_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Tag Ended" this "doEndTag")))
        (JR/fset this :logic true)
        (JR/invoke-super 'TransformTag this :jm_doEndTag_0)))



