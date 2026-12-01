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

(ns TransformInfoHttpStore (:require-macros [JR]))

(JR/register 'TransformInfoHttpStore 'TransformInfoHttp '[TransformInfoHttpStoreInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (TransformInfoHttp/jinit_3 this @l_propertiesHashMap @l_pageContext true) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'TransformInfoHttpStore)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jinit_3_oLjava_util_HashMap_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_databaseHashMap p_propertiesHashMap p_pageContext]
  (let [ l_databaseHashMap (volatile! p_databaseHashMap) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_stringBuffer (volatile! nil)]
        (TransformInfoHttp/jinit_3 this @l_databaseHashMap @l_propertiesHashMap @l_pageContext) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Database HashMap: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_databaseHashMap))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nProperties HashMap: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_propertiesHashMap))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "Constructor(HashMap, HashMap , PageContext)")))
        (JR/invoke this :jm_setStoreName_1 (JR/invoke @l_databaseHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))))
  this)

(declare jinit_3_oLjava_util_HashMap_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ jinit_3_oLorg_allbinary_business_context_modules_storefront_StoreFrontInterface_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_)
(defn jinit_3 [& jargs]
  (JR/overload "jinit_3" [["Ljava/util/HashMap;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jinit_3_oLjava_util_HashMap_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_]["Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jinit_3_oLorg_allbinary_business_context_modules_storefront_StoreFrontInterface_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_]] (rest jargs) jargs))

(defn jnew_3 [p_databaseHashMap p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'TransformInfoHttpStore)] (jinit_3 o p_databaseHashMap p_propertiesHashMap p_pageContext) o))

    
(defn jinit_3_oLorg_allbinary_business_context_modules_storefront_StoreFrontInterface_Ljava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_storeFrontInterface p_propertiesHashMap p_pageContext]
  (let [ l_storeFrontInterface (volatile! p_storeFrontInterface) l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext)]
        (TransformInfoHttp/jinit_2 this @l_propertiesHashMap @l_pageContext) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Properties HashMap: ") (JR/s (JR/to-string-of @l_propertiesHashMap))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/invoke this :jm_setStoreName_1 (JR/invoke @l_storeFrontInterface :jm_getName_0)))
  this)

    
(defn jm_getPath_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getStoreName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_getTemplateFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (JR/invoke this :jm_getPath_0) (JR/invoke this :jm_getTemplateFile_0))))

    
(defn jm_getObjectConfigFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (JR/invoke this :jm_getPath_0) (JR/invoke this :jm_getObjectConfigFile_0))))

    
(defn jm_getDataFilePath_0 [this]
  (let []
        (AbPath/jnew_2 (JR/invoke this :jm_getPath_0) (JR/invoke this :jm_getDataFile_0))))

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke-super 'TransformInfoHttp this :jm_setStoreName_1 @l_value)))
(JR/signature 'TransformInfoHttpStore :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/invoke-super 'TransformInfoHttp this :jm_getStoreName_0)))



