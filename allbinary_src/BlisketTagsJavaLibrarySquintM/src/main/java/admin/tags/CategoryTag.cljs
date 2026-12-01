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

(ns CategoryTag (:require-macros [JR]))

(JR/register 'CategoryTag 'TableTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :xsl nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (TableTag/jinit_0 this) (jinitfields this)
        (JR/invoke this :jm_setTagHelperFactory_1 (CategoryHelperFactory/jnew_0))
        (JR/invoke this :jm_setTagRequestHelperFactory_1 (CategoryRequestHelperFactory/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CategoryTag)] (jinit_0 o) o))

    
(defn jm_setXsl_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :xsl @l_value)))
(JR/signature 'CategoryTag :jm_setXsl_1 "Ljava/lang/String;" 'jm_setXsl_1)

    
(defn jm_viewCategory_0 [this]
  (let [ l_anyType (volatile! nil) l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (CategoryRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_helperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "viewCategory" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view a Category")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "viewCategory()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_viewCategories_0 [this]
  (let [ l_anyType (volatile! nil) l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_e (volatile! nil) l_error (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (CategoryRequestHelperFactory/jnew_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_helperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "viewCategories" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view a Categories")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "viewCategories()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_output (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (if (some? (JR/invoke this :jm_getCommand_0))
                    (do
                    (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :TEMPLATEFILENAME) (JR/fget this :xsl))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :VIEW)) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_viewCategory_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 @l_output))))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :VIEW)) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_viewCategories_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 @l_output))))
                        (do
                        (JR/jreturn (JR/invoke-super 'TableTag this :jm_doStartTag_0)))))))))
            (JR/jreturn (JR/sget 'CategoryTag "SKIP_BODY")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'CategoryTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'CategoryTag "SKIP_BODY"))) :else (throw jt))))))))



