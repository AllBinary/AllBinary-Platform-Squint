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
;; package org.allbinary.business.user.commerce.money.tax

(ns TaxFactory (:require-macros [JR]))

(JR/register 'TaxFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (TaxFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :TAXATIONFILENAME nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :TAXATIONFILENAME "taxationMethod.xml")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (TaxFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TaxFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_abeClientInformation p_storeFrontInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_storeFrontInterface (volatile! p_storeFrontInterface) l_stringBuffer (volatile! nil) l_abPath (volatile! nil) l_transformInfoObjectConfigData (volatile! nil) l_data (volatile! nil) l_document (volatile! nil) l_taxNameNodeList (volatile! nil) l_node (volatile! nil) l_nodeList (volatile! nil) l_classNameNode (volatile! nil) l_className (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 "generic")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/invoke @l_stringBuffer :jm_append_1 "taxes")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (vreset! l_abPath (AbPath/jnew_2 (JR/to-string-of @l_stringBuffer) (JR/fget this :TAXATIONFILENAME)))
        (vreset! l_transformInfoObjectConfigData (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0))
        (vreset! l_data (JR/invoke (CryptFileReader/jnew_2 (JR/fget @l_transformInfoObjectConfigData :UNCRYPTED_EXTENSION) (JR/fget @l_transformInfoObjectConfigData :ENCRYPTED_EXTENSION)) :jm_get_1 @l_abPath))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_data))
        (vreset! l_taxNameNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'TaxData "NAME")))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_taxNameNodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_taxNameNodeList :jm_item_1 @l_index))
            (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
            (if (some? @l_nodeList)
                (do
                (vreset! l_classNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DynamicObjectData "NAME") @l_nodeList))
                (if (some? @l_classNameNode)
                    (do
                    (vreset! l_className (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_classNameNode))
                    (JR/jreturn (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation @l_className)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAX))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Class Node Null" this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE)))))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAX))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Tax Name Node Node Children" this (JR/fget (JR/fget this :commonStrings) :GET_INSTANCE))))))))
        (SimpleStateTaxModule/jnew_0))))
(JR/signature 'TaxFactory :jm_getInstance_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_getInstance_2)



