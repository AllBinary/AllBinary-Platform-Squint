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
;; package org.allbinary.logic.visual.transform.info

(ns TransformInfoHttp (:require-macros [JR]))

(JR/register 'TransformInfoHttp 'TransformInfo '[TransformInfoHttpInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abContext nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_3_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_Z [this p_propertiesHashMap p_pageContext p_crud]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_crud (volatile! p_crud)]
        (TransformInfo/jinit_0 this) (jinitfields this)
        (JR/fset this :abContext (AbContext/jnew_2 @l_propertiesHashMap @l_pageContext))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this "Constructor(HashMap, PageContext, boolean)")))
        (JR/invoke this :jm_override_1 @l_propertiesHashMap))
  this)

(declare jinit_3_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_Z jinit_3_oLjavax_servlet_http_HttpServletRequest_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ jinit_3_oLjava_util_HashMap_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_)
(defn jinit_3 [& jargs]
  (JR/overload "jinit_3" [["Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;Z" jinit_3_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_Z]["Ljavax/servlet/http/HttpServletRequest;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jinit_3_oLjavax_servlet_http_HttpServletRequest_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_]["Ljava/util/HashMap;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jinit_3_oLjava_util_HashMap_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_]] (rest jargs) jargs))

(defn jnew_3 [p_propertiesHashMap p_pageContext p_crud ]
  (let [o (JR/alloc 'TransformInfoHttp)] (jinit_3 o p_propertiesHashMap p_pageContext p_crud) o))

    
(defn jinit_3_oLjavax_servlet_http_HttpServletRequest_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_request p_propertiesHashMap p_pageContext]
  (let [ l_request (volatile! p_request) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (TransformInfo/jinit_0 this) (jinitfields this)
        (JR/fset this :abContext (AbContext/jnew_2 @l_propertiesHashMap @l_pageContext))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this "Constructor(HttpServletRequest, HashMap, PageContext)")))
        (JR/invoke this :jm_set_1 (JR/invoke (RequestParams/jnew_1 @l_request) :jm_toHashMap_0))
        (JR/invoke this :jm_override_1 @l_propertiesHashMap))
  this)

    
(defn jinit_3_oLjava_util_HashMap_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_databaseHashMap p_propertiesHashMap p_pageContext]
  (let [ l_databaseHashMap (volatile! p_databaseHashMap) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (TransformInfo/jinit_0 this) (jinitfields this)
        (JR/fset this :abContext (AbContext/jnew_2 @l_propertiesHashMap @l_pageContext))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this "Constructor(HashMap, HashMap, PageContext)")))
        (JR/invoke this :jm_set_1 @l_databaseHashMap))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (TransformInfo/jinit_0 this) (jinitfields this)
        (JR/fset this :abContext (AbContext/jnew_2 @l_propertiesHashMap @l_pageContext))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this "Constructor(HashMap, PageContext)")))
        (JR/invoke this :jm_set_1 @l_propertiesHashMap))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'TransformInfoHttp)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jinit_1 [this p_parentViewOfThisTransformInfoInterface]
  (let [ l_parentViewOfThisTransformInfoInterface (volatile! p_parentViewOfThisTransformInfoInterface)]
        (TransformInfo/jinit_0 this) (jinitfields this)
        (JR/fset this :abContext (AbContext/jnew_2 (JR/invoke @l_parentViewOfThisTransformInfoInterface :jm_getPropertiesHashMap_0) (JR/invoke @l_parentViewOfThisTransformInfoInterface :jm_getPageContext_0))))
  this)

(defn jnew_1 [p_parentViewOfThisTransformInfoInterface ]
  (let [o (JR/alloc 'TransformInfoHttp)] (jinit_1 o p_parentViewOfThisTransformInfoInterface) o))

    
(defn jm_set_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_transformInfoData (volatile! nil) l_stringValidationUtil (volatile! nil) l_objectConfigString (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "set()")))
        (vreset! l_transformInfoData (JR/scall 'TransformInfoData :jm_getInstance_0))
        (JR/invoke this :jm_setName_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :NAME)))
        (JR/invoke this :jm_setStoreName_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (JR/invoke this :jm_setObjectFile_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTFILENAME)))
        (JR/invoke this :jm_setObject_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECT)))
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (vreset! l_objectConfigString (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTCONFIG)))
        (if (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 @l_objectConfigString 10 (JR/sget 'AbSqlData "MAXBLOB"))
            (do
            (JR/invoke this :jm_setObjectConfig_1 @l_objectConfigString))
            (do
            (JR/invoke this :jm_setObjectConfig_1 (JR/to-string-of (TransformInfoObjectConfig/jnew_1 this)))))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTCONFIGFILENAME))))
            (do
            (JR/invoke this :jm_setObjectConfigFile_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :OBJECTCONFIGFILENAME)))))
        (JR/invoke this :jm_setTemplateFile_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :TEMPLATEFILENAME)))
        (JR/invoke this :jm_setTemplate_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :TEMPLATE)))
        (JR/invoke this :jm_setDataFile_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :DATAFILENAME)))
        (JR/invoke this :jm_setData_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_transformInfoData :DATA)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke this :jm_log_0) this "set()")))))
(JR/signature 'TransformInfoHttp :jm_set_1 "Ljava/util/HashMap;" 'jm_set_1)

    
(defn jm_getWeblisketSession_0 [this]
  (let []
        (JR/invoke (JR/fget this :abContext) :jm_getWeblisketSession_0)))

    
(defn jm_getPageContext_0 [this]
  (let []
        (JR/invoke (JR/fget this :abContext) :jm_getPageContext_0)))

    
(defn jm_getPropertiesHashMap_0 [this]
  (let []
        (JR/invoke (JR/fget this :abContext) :jm_getPropertiesHashMap_0)))

    
(defn jm_getTemplateFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))) (JR/invoke this :jm_getTemplateFile_0))))

    
(defn jm_getObjectConfigFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))) (JR/invoke this :jm_getObjectConfigFile_0))))

    
(defn jm_getDataFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))) (JR/invoke this :jm_getDataFile_0))))



