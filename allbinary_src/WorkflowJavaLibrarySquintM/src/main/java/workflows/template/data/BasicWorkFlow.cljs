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
;; package workflows.template.data

(ns BasicWorkFlow (:require-macros [JR]))

(JR/register 'BasicWorkFlow nil '[WorkFlowInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :validationDomNodeInterface nil)
  (JR/fdefault this :propertiesHashMap nil)
  (JR/fdefault this :pageContext nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :WORKFLOW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this "BasicWorkFlow()")))
        (JR/fset this :propertiesHashMap @l_propertiesHashMap)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :validationDomNodeInterface (JR/invoke (JR/scall 'TransformFactory :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) @l_propertiesHashMap @l_pageContext)))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'BasicWorkFlow)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_get_1 (JR/fget (JR/scall 'WorkFlowData :jm_getInstance_0) :NAME))))

    
(defn jm_getPropertiesHashMap_0 [this]
  (let []
        (JR/fget this :propertiesHashMap)))

    
(defn jm_getPageContext_0 [this]
  (let []
        (JR/fget this :pageContext)))

    
(defn jm_process_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :WORKFLOW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :PROCESS))))
        (if (JR/invoke (JR/invoke (JR/fget this :validationDomNodeInterface) :jm_isValid_0) :jm_booleanValue_0)
            (do
            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (JR/invoke (JR/fget this :validationDomNodeInterface) :jm_view_0))
            (JR/s javax.servlet.jsp.tagext.TagSupport/EVAL_BODY_INCLUDE))
            (do
            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (JR/invoke (JR/fget this :validationDomNodeInterface) :jm_validationInfo_0))
            (JR/s javax.servlet.jsp.tagext.TagSupport/SKIP_BODY)))))



