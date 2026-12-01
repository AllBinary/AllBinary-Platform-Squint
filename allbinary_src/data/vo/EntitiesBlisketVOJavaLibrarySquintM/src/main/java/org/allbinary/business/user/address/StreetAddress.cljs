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
;; package org.allbinary.business.user.address

(ns StreetAddress (:require-macros [JR]))

(JR/register 'StreetAddress nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :street nil)
  (JR/fdefault this :city nil)
  (JR/fdefault this :state nil)
  (JR/fdefault this :code nil)
  (JR/fdefault this :country nil)
  (JR/fdefault this :isDefault false)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :isDefault false)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StreetAddress)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_nameNode (volatile! nil) l_streetNode (volatile! nil) l_cityNode (volatile! nil) l_stateNode (volatile! nil) l_codeNode (volatile! nil) l_countryNode (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_nameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :name (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_nameNode))
        (vreset! l_streetNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "STREET") (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :street (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_streetNode))
        (vreset! l_cityNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "CITY") (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :city (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_cityNode))
        (vreset! l_stateNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "STATE") (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :state (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_stateNode))
        (vreset! l_codeNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "CODE") (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :code (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_codeNode))
        (vreset! l_countryNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'StreetAddressData "COUNTRY") (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :country (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_countryNode))
        (JR/invoke this :jm_log_0))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_business_user_address_StreetAddress_ jinit_1_oLjavax_servlet_http_HttpServletRequest_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/business/user/address/StreetAddress;" jinit_1_oLorg_allbinary_business_user_address_StreetAddress_]["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'StreetAddress)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLorg_allbinary_business_user_address_StreetAddress_ [this p_streetAddress]
  (let [ l_streetAddress (volatile! p_streetAddress)]
    nil (jinitfields this)
        (JR/fset this :id (JR/invoke @l_streetAddress :jm_getId_0))
        (JR/fset this :name (JR/invoke @l_streetAddress :jm_getName_0))
        (JR/fset this :street (JR/invoke @l_streetAddress :jm_getStreet_0))
        (JR/fset this :city (JR/invoke @l_streetAddress :jm_getCity_0))
        (JR/fset this :state (JR/invoke @l_streetAddress :jm_getState_0))
        (JR/fset this :code (JR/invoke @l_streetAddress :jm_getCode_0))
        (JR/fset this :country (JR/invoke @l_streetAddress :jm_getCountry_0))
        (JR/fset this :isDefault (JR/invoke @l_streetAddress :jm_isDefault_0))
        (JR/invoke this :jm_log_0))
  this)

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_request]
  (let [ l_request (volatile! p_request)]
    nil (jinitfields this)
        (JR/invoke this :jm_setId_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'StreetAddressData "ID")))
        (JR/invoke this :jm_setName_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'StreetAddressData "NAME")))
        (JR/invoke this :jm_setStreet_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'StreetAddressData "STREET")))
        (JR/invoke this :jm_setCity_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'StreetAddressData "CITY")))
        (JR/invoke this :jm_setState_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'StreetAddressData "STATE")))
        (JR/invoke this :jm_setCode_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'StreetAddressData "CODE")))
        (JR/invoke this :jm_setCountry_1 (JR/invoke @l_request :jm_getParameter_1 (JR/sget 'StreetAddressData "COUNTRY")))
        (JR/invoke this :jm_log_0))
  this)

    
(defn jinit_6 [this p_name p_street p_city p_state p_code p_country]
  (let [ l_name (volatile! p_name) l_street (volatile! p_street) l_city (volatile! p_city) l_state (volatile! p_state) l_code (volatile! p_code) l_country (volatile! p_country)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/fset this :street @l_street)
        (JR/fset this :city @l_city)
        (JR/fset this :state @l_state)
        (JR/fset this :code @l_code)
        (JR/fset this :country @l_country)
        (JR/invoke this :jm_log_0))
  this)

(defn jnew_6 [p_name p_street p_city p_state p_code p_country ]
  (let [o (JR/alloc 'StreetAddress)] (jinit_6 o p_name p_street p_city p_state p_code p_country) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_address]
  (let [ l_address (volatile! p_address) l_def (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :id (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "ID")))
        (JR/fset this :name (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "NAME")))
        (JR/fset this :street (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "STREET")))
        (JR/fset this :city (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "CITY")))
        (JR/fset this :state (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "STATE")))
        (JR/fset this :code (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "CODE")))
        (JR/fset this :country (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "COUNTRY")))
        (vreset! l_def (JR/invoke @l_address :jm_get_1 (JR/sget 'StreetAddressData "DEFAULT")))
        (if (and (some? @l_def) (== (JR/invoke @l_def :jm_compareTo_1 (JR/sget 'StreetAddressData "DEFAULT")) 0))
            (do
            (JR/fset this :isDefault true))
            (do
            (JR/fset this :isDefault false)))
        (JR/invoke this :jm_log_0))
  this)

    
(defn jm_log_0 [this]
  (let []
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Created Address: \n") (JR/s (JR/invoke this :jm_toHashMap_0))) this "log")))))

    
(defn jm_setId_1 [this p_id]
  (let [ l_id (volatile! p_id)]
        (JR/fset this :id @l_id)))
(JR/signature 'StreetAddress :jm_setId_1 "Ljava/lang/String;" 'jm_setId_1)

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'StreetAddress :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setStreet_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :street @l_value)))
(JR/signature 'StreetAddress :jm_setStreet_1 "Ljava/lang/String;" 'jm_setStreet_1)

    
(defn jm_setCity_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :city @l_value)))
(JR/signature 'StreetAddress :jm_setCity_1 "Ljava/lang/String;" 'jm_setCity_1)

    
(defn jm_setState_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :state @l_value)))
(JR/signature 'StreetAddress :jm_setState_1 "Ljava/lang/String;" 'jm_setState_1)

    
(defn jm_setCode_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :code @l_value)))
(JR/signature 'StreetAddress :jm_setCode_1 "Ljava/lang/String;" 'jm_setCode_1)

    
(defn jm_setCountry_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :country @l_value)))
(JR/signature 'StreetAddress :jm_setCountry_1 "Ljava/lang/String;" 'jm_setCountry_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getStreet_0 [this]
  (let []
        (JR/fget this :street)))

    
(defn jm_getCity_0 [this]
  (let []
        (JR/fget this :city)))

    
(defn jm_getState_0 [this]
  (let []
        (JR/fget this :state)))

    
(defn jm_getCode_0 [this]
  (let []
        (JR/fget this :code)))

    
(defn jm_getCountry_0 [this]
  (let []
        (JR/fget this :country)))

    
(defn jm_getId_0 [this]
  (let []
        (JR/fget this :id)))

    
(defn jm_isDefault_0 [this]
  (let []
        (JR/fget this :isDefault)))

    
(defn jm_isEmpty_0 [this]
  (let [ l_EMPTY_STRING (volatile! nil)](JR/method
        (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (if (and (and (and (and (and (and (and (and (and (and (and (nil? (JR/invoke this :jm_getName_0)) (== (JR/invoke (JR/invoke this :jm_getName_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getStreet_0))) (== (JR/invoke (JR/invoke this :jm_getStreet_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getCity_0))) (== (JR/invoke (JR/invoke this :jm_getCity_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getState_0))) (== (JR/invoke (JR/invoke this :jm_getState_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getCode_0))) (== (JR/invoke (JR/invoke this :jm_getCode_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getCountry_0))) (== (JR/invoke (JR/invoke this :jm_getCountry_0) :jm_compareTo_1 @l_EMPTY_STRING) 0))
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_isValid_0 [this]
  (let [ l_EMPTY_STRING (volatile! nil)](JR/method
        (vreset! l_EMPTY_STRING (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
        (if (or (or (or (or (or (or (or (or (or (or (or (nil? (JR/invoke this :jm_getName_0)) (== (JR/invoke (JR/invoke this :jm_getName_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getStreet_0))) (== (JR/invoke (JR/invoke this :jm_getStreet_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getCity_0))) (== (JR/invoke (JR/invoke this :jm_getCity_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getState_0))) (== (JR/invoke (JR/invoke this :jm_getState_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getCode_0))) (== (JR/invoke (JR/invoke this :jm_getCode_0) :jm_compareTo_1 @l_EMPTY_STRING) 0)) (nil? (JR/invoke this :jm_getCountry_0))) (== (JR/invoke (JR/invoke this :jm_getCountry_0) :jm_compareTo_1 @l_EMPTY_STRING) 0))
            (do
            (JR/jreturn false)))
        true)))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_stringValidationUtil (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Address Failed To Validate - All fields must contain data.<br></br>")
        (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/invoke this :jm_getName_0) (JR/sget 'StreetAddressData "MIN") (JR/sget 'StreetAddressData "MAX")))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid name")
            (JR/invoke @l_stringBuffer :jm_append_1 "<br></br>")))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/invoke this :jm_getStreet_0) (JR/sget 'StreetAddressData "MIN") (JR/sget 'StreetAddressData "MAX")))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid street")
            (JR/invoke @l_stringBuffer :jm_append_1 "<br></br>")))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/invoke this :jm_getCity_0) (JR/sget 'StreetAddressData "MIN") (JR/sget 'StreetAddressData "MAX")))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid city")
            (JR/invoke @l_stringBuffer :jm_append_1 "<br></br>")))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/invoke this :jm_getState_0) (JR/sget 'StreetAddressData "MIN") (JR/sget 'StreetAddressData "MAX")))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid state")
            (JR/invoke @l_stringBuffer :jm_append_1 "<br></br>")))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/invoke this :jm_getCode_0) (JR/sget 'StreetAddressData "MIN") (JR/sget 'StreetAddressData "MAX")))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid zipcode")
            (JR/invoke @l_stringBuffer :jm_append_1 "<br></br>")))
        (if (not (JR/invoke @l_stringValidationUtil :jm_isValidRequired_3 (JR/invoke this :jm_getCountry_0) (JR/sget 'StreetAddressData "MIN") (JR/sget 'StreetAddressData "MAX")))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a valid country")
            (JR/invoke @l_stringBuffer :jm_append_1 "<br></br>")))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'StreetAddressData "FORM")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke this :jm_toXmlNode_1 @l_document))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGINGERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "toValidationInfoNode" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StreetAddress :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'StreetAddressData "ID") (JR/fget this :id))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'StreetAddressData "NAME") (JR/fget this :name))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'StreetAddressData "STREET") (JR/fget this :street))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'StreetAddressData "CITY") (JR/fget this :city))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'StreetAddressData "STATE") (JR/fget this :state))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'StreetAddressData "CODE") (JR/fget this :code))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'StreetAddressData "COUNTRY") (JR/fget this :country))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_stringUtil (volatile! nil) l_hashMap (volatile! nil) l_keySet (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_node (volatile! nil) l_name (volatile! nil) l_value (volatile! nil) l_i (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (vreset! l_keySet (JR/invoke @l_hashMap :jm_keySet_0))
        (vreset! l_keyArray (JR/invoke @l_keySet :jm_toArray_0))
        (vreset! l_size (JR/alen @l_keyArray))
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'StreetAddressData "ADDRESS")))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_name (JR/aget* @l_keyArray @l_i))
            (vreset! l_value (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 @l_name)))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document @l_name @l_value))))
        @l_node))
(JR/signature 'StreetAddress :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



