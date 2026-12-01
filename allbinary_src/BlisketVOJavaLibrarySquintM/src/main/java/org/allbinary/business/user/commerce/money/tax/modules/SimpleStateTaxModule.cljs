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
;; package org.allbinary.business.user.commerce.money.tax.modules

(ns SimpleStateTaxModule (:require-macros [JR]))

(JR/register 'SimpleStateTaxModule nil '[TaxModuleInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :streetAddress nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :ALL nil)
  (JR/fdefault this :STATETAXPATH nil)
  (JR/fdefault this :STATETAXFILE nil)
  (JR/fdefault this :document nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :ALL (JR/fget (JR/scall 'CommonPhoneStrings :jm_getInstance_0) :STAR))
    (JR/fset this :STATETAXPATH "/generic/taxes/")
    (JR/fset this :STATETAXFILE "stateTaxation.xml")
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SimpleStateTaxModule)] (jinit_0 o) o))

    
(defn jm_getTaxRate_2 [this p_streetAddress p_storeFrontInterface]
  (let [ l_streetAddress (volatile! p_streetAddress) l_storeFrontInterface (volatile! p_storeFrontInterface) l_fileAbPath (volatile! nil) l_data (volatile! nil) l_state (volatile! nil) l_country (volatile! nil) l_nodeList (volatile! nil) l_node (volatile! nil) l_taxNodeChildren (volatile! nil) l_streetAddressNode (volatile! nil) l_taxableStreetAddress (volatile! nil) l_stringValidationUtil (volatile! nil) l_rateNode (volatile! nil) l_taxRate (volatile! nil) l_taxRateFloat (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/fset this :streetAddress @l_streetAddress)
        (JR/fset this :storeFrontInterface @l_storeFrontInterface)
        (vreset! l_fileAbPath (AbPath/jnew_2 (str (JR/s (str (JR/s (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH)))) (JR/s (JR/invoke (JR/fget this :storeFrontInterface) :jm_getName_0)))) (JR/s (JR/fget this :STATETAXPATH))) (JR/fget this :STATETAXFILE)))
        (vreset! l_data (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 @l_fileAbPath))
        (JR/fset this :document (JR/scall 'DomDocumentHelper :jm_create_1 @l_data))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAX))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Tax Doc: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/fget this :document)))) this "getTaxRate")))
        (vreset! l_state (JR/invoke (JR/fget this :streetAddress) :jm_getState_0))
        (vreset! l_country (JR/invoke (JR/fget this :streetAddress) :jm_getCountry_0))
        (vreset! l_state (JR/invoke @l_state :jm_toUpperCase_0))
        (vreset! l_nodeList (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/sget 'TaxData "NAME")))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (vreset! l_taxNodeChildren (JR/invoke @l_node :jm_getChildNodes_0))
            (vreset! l_streetAddressNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "NAME") @l_taxNodeChildren))
            (vreset! l_taxableStreetAddress (StreetAddress/jnew_1 @l_streetAddressNode))
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (if (and (and (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_country)) (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke @l_taxableStreetAddress :jm_getCountry_0)))) (== (JR/invoke @l_country :jm_compareTo_1 (JR/invoke @l_taxableStreetAddress :jm_getCountry_0)) 0))
                (do
                (if (and (and (some? @l_state) (some? (JR/invoke @l_taxableStreetAddress :jm_getState_0))) (== (JR/invoke @l_state :jm_compareTo_1 (JR/invoke @l_taxableStreetAddress :jm_getState_0)) 0))
                    (do
                    (vreset! l_rateNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'TaxData "RATE") @l_taxNodeChildren))
                    (vreset! l_taxRate (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_rateNode))
                    (vreset! l_taxRateFloat (double (* (double (JR/c2i (JR/invoke (double @l_taxRate) :jm_floatValue_0))) 0.01)))
                    (JR/jreturn @l_taxRateFloat)))))))
        (double 0))))
(JR/signature 'SimpleStateTaxModule :jm_getTaxRate_2 "Lorg/allbinary/business/user/address/StreetAddress;Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_getTaxRate_2)

    
(defn jm_isValid_2 [this p_streetAddress p_storeFrontInterface]
  (let [ l_streetAddress (volatile! p_streetAddress) l_storeFrontInterface (volatile! p_storeFrontInterface) l_fileAbPath (volatile! nil) l_data (volatile! nil) l_country (volatile! nil) l_rootNode (volatile! nil) l_nodeList (volatile! nil) l_node (volatile! nil) l_taxNodeChildren (volatile! nil) l_streetAddressNode (volatile! nil) l_stringBuffer (volatile! nil) l_taxableStreetAddress (volatile! nil) l_stringValidationUtil (volatile! nil) l_state (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/fset this :streetAddress @l_streetAddress)
            (JR/fset this :storeFrontInterface @l_storeFrontInterface)
            (vreset! l_fileAbPath (AbPath/jnew_2 (str (JR/s (str (JR/s (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH)))) (JR/s (JR/invoke (JR/fget this :storeFrontInterface) :jm_getName_0)))) (JR/s (JR/fget this :STATETAXPATH))) (JR/fget this :STATETAXFILE)))
            (vreset! l_data (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_get_1 @l_fileAbPath))
            (JR/fset this :document (JR/scall 'DomDocumentHelper :jm_create_1 @l_data))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAX))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Tax Doc: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/fget this :document)))) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (vreset! l_country (JR/invoke (JR/fget this :streetAddress) :jm_getCountry_0))
            (vreset! l_rootNode (JR/invoke (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/fget (JR/scall 'TransformInfoObjectConfigData :jm_getInstance_0) :NAME)) :jm_item_1 0))
            (vreset! l_nodeList (JR/invoke (JR/fget this :document) :jm_getElementsByTagName_1 (JR/sget 'TaxData "NAME")))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_node (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (vreset! l_taxNodeChildren (JR/invoke @l_node :jm_getChildNodes_0))
                (vreset! l_streetAddressNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "NAME") @l_taxNodeChildren))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAX))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "StreetAddress Node: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_streetAddressNode :jm_getNodeName_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " Value: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_streetAddressNode :jm_getNodeValue_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 " Number Of Children: ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/i32 (JR/invoke (JR/invoke @l_streetAddressNode :jm_getChildNodes_0) :jm_getLength_0)))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (vreset! l_taxableStreetAddress (StreetAddress/jnew_1 @l_streetAddressNode))
                (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
                (if (and (and (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_country)) (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke @l_taxableStreetAddress :jm_getCountry_0)))) (== (JR/invoke (JR/invoke @l_taxableStreetAddress :jm_getCountry_0) :jm_compareTo_1 (JR/fget this :ALL)) 0))
                    (do
                    (JR/jreturn true)))
                (if (and (and (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 @l_country)) (not (JR/invoke @l_stringValidationUtil :jm_isEmpty_1 (JR/invoke @l_taxableStreetAddress :jm_getCountry_0)))) (== (JR/invoke @l_country :jm_compareTo_1 (JR/invoke @l_taxableStreetAddress :jm_getCountry_0)) 0))
                    (do
                    (vreset! l_state (JR/invoke (JR/fget this :streetAddress) :jm_getState_0))
                    (if (some? @l_state)
                        (do
                        (JR/jreturn true)))))))
            (JR/jreturn false))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'SimpleStateTaxModule :jm_isValid_2 "Lorg/allbinary/business/user/address/StreetAddress;Lorg/allbinary/business/context/modules/storefront/StoreFrontInterface;" 'jm_isValid_2)



