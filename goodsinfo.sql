-- phpMyAdmin SQL Dump
-- version 3.2.3
-- http://www.phpmyadmin.net
--
-- 호스트: localhost
-- 처리한 시간: 19-03-25 23:57 
-- 서버 버전: 5.1.41
-- PHP 버전: 5.2.12

SET SQL_MODE="NO_AUTO_VALUE_ON_ZERO";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

--
-- 데이터베이스: `basicjsp`
--

-- --------------------------------------------------------

--
-- 테이블 구조 `goodsinfo`
--

CREATE TABLE IF NOT EXISTS `goodsinfo` (
  `code` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(20) NOT NULL,
  `writer` varchar(10) NOT NULL,
  `tel` varchar(20) NOT NULL,
  `email` varchar(30) NOT NULL,
  `price` int(11) NOT NULL,
  PRIMARY KEY (`code`)
) ENGINE=MyISAM  DEFAULT CHARSET=utf8 AUTO_INCREMENT=6 ;

--
-- 테이블의 덤프 데이터 `goodsinfo`
--

INSERT INTO `goodsinfo` (`code`, `title`, `writer`, `tel`, `email`, `price`) VALUES
(1, 'C언어를 배우자', '홍길동', '010-2311-3323', 'gdhong@hanmail.net', 20009),
(3, 'C++를 배우자', '이순신', '010-1231-3333', 'shkim@naver.com', 12000),
(4, '파이썬 강의', '파르빼', '010-8291-3323', 'ppp@nate.com', 9900),
(5, 'GO를 배우자', '구글', '010-7322-1133', 'good@naver.com', 9900);
