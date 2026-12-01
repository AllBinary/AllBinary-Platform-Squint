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
;; package org.allbinary.business.user.commerce.shipping

(ns ShippingMethodsFactory (:require-macros [JR]))

(JR/register 'ShippingMethodsFactory nil '[])

(def jsv_SHIPPINGMETHODSFILEPATHSTRING (atom nil))
(def jsv_SHIPPINGMETHODSFILENAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SHIPPINGMETHODSFILEPATHSTRING [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGMETHODSFILEPATHSTRING)
(defn jstatic_set_SHIPPINGMETHODSFILEPATHSTRING [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGMETHODSFILEPATHSTRING v))
(defn jstatic_SHIPPINGMETHODSFILENAME [] (JR/ensure-init jclinit-state jclinit) @jsv_SHIPPINGMETHODSFILENAME)
(defn jstatic_set_SHIPPINGMETHODSFILENAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SHIPPINGMETHODSFILENAME v))

(defn jclinit_p1 []
  (let [this nil]
    (let [ l_stringBuffer (volatile! nil) l_sep (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_sep (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "generic")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 "shipping")
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (ShippingMethodsFactory/jstatic_set_SHIPPINGMETHODSFILEPATHSTRING (JR/to-string-of @l_stringBuffer)))
    (reset! jsv_SHIPPINGMETHODSFILENAME "shippingMethods.xml")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :defaultShippingMethodInterface nil)
  (JR/fdefault this :document nil)
  (JR/fdefault this :shippingVector nil)
  this)

    
    
(defn jinit_2 [this p_abeClientInformation p_storeFrontInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_storeFrontInterface (volatile! p_storeFrontInterface) l_stringBuffer (volatile! nil) l_sep (volatile! nil) l_abPath (volatile! nil) l_data (volatile! nil) l_nodeList (volatile! nil) l_node (volatile! nil) l_shippingMethodNodeChildren (volatile! nil) l_shippingMethodNameNode (volatile! nil) l_classNameNode (volatile! nil) l_shippingMethodClassName (volatile! nil) l_shippingMethodInterface (volatile! nil) l_defaultShippingMethodNameNode (volatile! nil) l_defaultShippingMethodNameNodeValue (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_sep (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_sep)
        (JR/invoke @l_stringBuffer :jm_append_1 (ShippingMethodsFactory/jstatic_SHIPPINGMETHODSFILEPATHSTRING))
        (vreset! l_abPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (ShippingMethodsFactory/jstatic_SHIPPINGMETHODSFILENAME)))
        (vreset! l_data (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 @l_abPath))
        (JR/fset this :document (JR/scall 'DomDocumentHelper :jm_create_1 @l_data))
        (JR/fset this :shippingVector (BasicArrayListD/jnew_0))
        (vreset! l_nodeList (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/sget 'ShippingMethodsData "NAME")))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (vreset! l_shippingMethodNodeChildren (JR/invoke @l_node :jm_getChildNodes_0))
            (vreset! l_shippingMethodNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'ShippingMethodData "NAME") @l_shippingMethodNodeChildren))
            (vreset! l_classNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DynamicObjectData "NAME") (JR/invoke @l_shippingMethodNameNode :jm_getChildNodes_0)))
            (vreset! l_shippingMethodClassName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_classNameNode))
            (vreset! l_shippingMethodInterface (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_shippingMethodClassName))
            (JR/invoke (JR/fget this :shippingVector) :jm_add_1 @l_shippingMethodInterface)
            (vreset! l_defaultShippingMethodNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'ShippingMethodData "DEFAULT") (JR/invoke @l_shippingMethodNameNode :jm_getChildNodes_0)))
            (vreset! l_defaultShippingMethodNameNodeValue (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_defaultShippingMethodNameNode))
            (if (and (some? @l_defaultShippingMethodNameNodeValue) (== (JR/invoke @l_defaultShippingMethodNameNodeValue :jm_compareTo_1 (JR/sget 'ShippingMethodData "DEFAULT")) 0))
                (do
                (JR/fset this :defaultShippingMethodInterface @l_shippingMethodInterface)))))
        (if (< (JR/invoke (JR/fget this :shippingVector) :jm_size_0) 1)
            (do
            (JR/fset this :defaultShippingMethodInterface (BasicWeightShippingModuleView/jnew_0))
            (JR/invoke (JR/fget this :shippingVector) :jm_add_1 (JR/fget this :defaultShippingMethodInterface))
            (JR/invoke (JR/fget this :shippingVector) :jm_add_1 (NoShippingModuleView/jnew_0)))))
  this)

(defn jnew_2 [p_abeClientInformation p_storeFrontInterface ]
  (let [o (JR/alloc 'ShippingMethodsFactory)] (jinit_2 o p_abeClientInformation p_storeFrontInterface) o))

    
(defn jm_getInstance_0 [this]
  (let []
        (JR/fget this :shippingVector)))

    
(defn jm_getDefaultInstance_0 [this]
  (let []
        (JR/fget this :defaultShippingMethodInterface)))



