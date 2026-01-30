<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>게시글 작성 | Simple Board</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
<style>
body {
	background-color: #f8f9fa;
}

.write-container {
	max-width: 800px;
	margin: 50px auto;
}

.card {
	border: none;
	border-radius: 15px;
	box-shadow: 0 0 20px rgba(0, 0, 0, 0.1);
}

.card-header {
	background-color: #4e73df;
	color: white;
	border-radius: 15px 15px 0 0 !important;
	padding: 20px;
}

.form-label {
	font-weight: 600;
	color: #444;
}

.btn-submit {
	background-color: #4e73df;
	border: none;
	padding: 10px 25px;
}

.btn-submit:hover {
	background-color: #2e59d9;
}
</style>
</head>
<body>

	<div class="container write-container">
		<div class="card">
			<div class="card-header">
				<h4 class="mb-0">
					<i class="bi bi-pencil-square me-2"></i>회원가입
				</h4>
			</div>
			<div class="card-body p-4">
				<form action="/member/insert" method="post">

					<div class="mb-4">
						<label for="id" class="form-label">아이디</label> <input type="id"
							class="form-control form-control-lg" id="id" name="id"
							placeholder="아이디를 입력해 주세요" required>
					</div>

					<div class="mb-4">
						<label for="writer" class="form-label">비밀번호</label>
						<div class="input-group">
							<span class="input-group-text"><i class="bi bi-person"></i></span>
							<input type="password" class="form-control" id="pw" name="pw"
								placeholder="비밀번호를 입력하세요" required>
						</div>
					</div>

					<div class="mb-4">
						<label for="name" class="form-label">이름</label> <input type="name"
							class="form-control form-control-lg" id="name" name="name"
							placeholder="이름을 입력해 주세요" required>
					</div>

					<div class="mb-4">
						<label for="coin" class="form-label">코인</label> <input type="coin"
							class="form-control form-control-lg" id="coin" name="coin"
							placeholder="숫자만 입력해 주세요" required>
					</div>

					<hr class="my-4">

					<div class="d-flex justify-content-end gap-2">
						<a href="/member/memberList"><button type="button"
								class="btn btn-outline-secondary">회원리스트</button></a>
						<button type="submit" class="btn btn-primary btn-submit">
							</i> 회원등록
						</button>
						<button type="reset" class="btn btn-primary btn-submit">
							회원등록취소</button>
					</div>

				</form>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>